// [realdelay patch] 改造版 v2rayN 的无头“真延迟”三连测入口。
// Program.Main 第一行调用：args 命中 --realdelay 时不启动 Avalonia，直接接管进程。
// 用法：v2rayN --realdelay --nodes ips.txt [--template tpl.txt] --out out.csv
//        [--rounds 3] [--batch 400] [--concurrency 400] [--timeout 5000] [--limit 0]
// 内核复用 v2rayN 目录约定下的 bin/xray/xray；每节点一个本地 socks 入口，
// 出站按节点自身的 vless(ws/tls) 参数生成，通过 socks 真实请求 generate_204，
// 耗时即真连接延迟（0 表示该轮失败），与 GUI 里 Realping 同语义。

namespace v2rayN.Desktop;

internal static partial class RealdelayCli
{
    public static bool TryRun(string[]? args)
    {
        if (args == null || args.Length == 0 ||
            !args.Any(t => string.Equals(t, "--realdelay", StringComparison.OrdinalIgnoreCase)))
        {
            return false;
        }

        try
        {
            RunAsync(args).GetAwaiter().GetResult();
        }
        catch (Exception ex)
        {
            Console.Error.WriteLine("[realdelay] fatal: " + ex);
            Environment.ExitCode = 3;
        }
        return true;
    }

    private static async Task RunAsync(string[] args)
    {
        var a = ParseArgs(args);
        var nodesFile = Get(a, "--nodes");
        if (nodesFile.Length == 0 || !System.IO.File.Exists(nodesFile))
        {
            throw new FileNotFoundException("nodes file not found: " + nodesFile);
        }

        var outFile = Get(a, "--out", "realdelay.csv");
        var rounds = Math.Clamp(GetInt(a, "--rounds", 3), 1, 5);
        var batch = Math.Clamp(GetInt(a, "--batch", 400), 1, 2000);
        var conc = Math.Clamp(GetInt(a, "--concurrency", 400), 1, 2000);
        var timeout = Math.Clamp(GetInt(a, "--timeout", 5000), 1000, 60000);
        var limit = GetInt(a, "--limit", 0);
        var url = Get(a, "--url", "https://www.gstatic.com/generate_204");

        var xray = Get(a, "--xray",
            System.IO.Path.Combine(AppContext.BaseDirectory, "bin", "xray", "xray"));
        if (!System.IO.File.Exists(xray))
        {
            throw new FileNotFoundException("xray core not found: " + xray);
        }

        var nodes = LoadNodes(nodesFile, Get(a, "--template"), limit);
        if (nodes.Count == 0)
        {
            throw new InvalidOperationException("no valid node parsed from " + nodesFile);
        }

        Console.WriteLine($"[realdelay] nodes={nodes.Count} rounds={rounds} batch={batch} " +
                          $"concurrency={conc} timeout={timeout}ms url={url}");

        var rows = nodes.Select(n => new RlRow(n, rounds)).ToArray();
        var workDir = System.IO.Path.Combine(System.IO.Path.GetTempPath(),
            "realdelay_" + Guid.NewGuid().ToString("N")[..8]);
        System.IO.Directory.CreateDirectory(workDir);

        const int portBase = 24000;
        var swAll = System.Diagnostics.Stopwatch.StartNew();

        try
        {
            for (var start = 0; start < rows.Length; start += batch)
            {
                var sub = rows.Skip(start).Take(batch).ToArray();
                var cfgPath = System.IO.Path.Combine(workDir, "config.json");
                BuildConfig(sub, portBase, cfgPath);

                using var proc = StartXray(xray, cfgPath, workDir);
                if (!await WaitReadyAsync(portBase, 20000).ConfigureAwait(false))
                {
                    Console.Error.WriteLine($"[realdelay] batch {start}: xray 未就绪，本批记为失败");
                }

                var handlers = new System.Net.Http.SocketsHttpHandler[sub.Length];
                var clients = new System.Net.Http.HttpClient[sub.Length];
                for (var i = 0; i < sub.Length; i++)
                {
                    handlers[i] = new System.Net.Http.SocketsHttpHandler
                    {
                        Proxy = new System.Net.WebProxy($"socks5://127.0.0.1:{portBase + i}"),
                        UseProxy = true,
                        ConnectTimeout = TimeSpan.FromMilliseconds(timeout),
                        AllowAutoRedirect = false,
                    };
                    clients[i] = new System.Net.Http.HttpClient(handlers[i], false)
                    {
                        Timeout = TimeSpan.FromMilliseconds(timeout),
                    };
                }

                try
                {
                    for (var r = 0; r < rounds; r++)
                    {
                        var round = r;
                        var sem = new SemaphoreSlim(conc, conc);
                        var swRound = System.Diagnostics.Stopwatch.StartNew();
                        var tasks = new List<Task>(sub.Length);
                        for (var i = 0; i < sub.Length; i++)
                        {
                            var idx = i;
                            tasks.Add(Task.Run(async () =>
                            {
                                await sem.WaitAsync().ConfigureAwait(false);
                                try
                                {
                                    sub[idx].Ms[round] = await PingAsync(clients[idx], url).ConfigureAwait(false);
                                }
                                finally
                                {
                                    sem.Release();
                                }
                            }));
                        }

                        await Task.WhenAll(tasks).ConfigureAwait(false);
                        sem.Dispose();

                        var ok = sub.Count(x => x.Ms[round] > 0);
                        Console.WriteLine($"[realdelay] round {round + 1}/{rounds} " +
                                          $"nodes {start}..{start + sub.Length - 1} " +
                                          $"ok={ok}/{sub.Length} {swRound.ElapsedMilliseconds}ms");
                        await Task.Delay(1000).ConfigureAwait(false);
                    }
                }
                finally
                {
                    foreach (var c in clients)
                    {
                        c.Dispose();
                    }
                    foreach (var h in handlers)
                    {
                        h.Dispose();
                    }
                    try
                    {
                        if (!proc.HasExited)
                        {
                            proc.Kill(true);
                        }
                    }
                    catch
                    {
                        // ignore
                    }
                    await Task.Delay(300).ConfigureAwait(false);
                }
            }
        }
        finally
        {
            WriteCsv(outFile, rows, rounds);
        }

        swAll.Stop();
        var allOk = rows.Count(x => x.Ms.All(v => v > 0));
        var anyOk = rows.Count(x => x.Ms.Any(v => v > 0));
        Console.WriteLine($"[realdelay] summary: total={rows.Length} any_ok={anyOk} " +
                          $"all_rounds_ok={allOk} elapsed={swAll.Elapsed.TotalSeconds:F1}s");
        Console.WriteLine($"[realdelay] wrote {outFile}");
    }

    private static void WriteCsv(string outFile, IReadOnlyList<RlRow> rows, int rounds)
    {
        var dir = System.IO.Path.GetDirectoryName(outFile);
        if (!string.IsNullOrEmpty(dir))
        {
            System.IO.Directory.CreateDirectory(dir);
        }

        var sb = new StringBuilder();
        sb.Append("ip,port");
        for (var r = 0; r < rounds; r++)
        {
            sb.Append(",round").Append(r + 1).Append("_ms");
        }
        sb.Append(",ok_rounds,min_ms,median_ms\n");

        foreach (var row in rows)
        {
            sb.Append(row.N.Ip).Append(',').Append(row.N.Port);
            var vals = new List<int>();
            for (var r = 0; r < rounds; r++)
            {
                var v = row.Ms[r];
                sb.Append(',').Append(v > 0 ? v.ToString(CultureInfo.InvariantCulture) : "-1");
                if (v > 0)
                {
                    vals.Add(v);
                }
            }

            var minV = -1;
            var medV = -1;
            if (vals.Count > 0)
            {
                vals.Sort();
                minV = vals[0];
                medV = vals[(vals.Count - 1) / 2];
            }
            sb.Append(',').Append(vals.Count).Append(',').Append(minV).Append(',').Append(medV).Append('\n');
        }

        System.IO.File.WriteAllText(outFile, sb.ToString(), new UTF8Encoding(true));
    }

    private static Dictionary<string, string> ParseArgs(string[] args)
    {
        var d = new Dictionary<string, string>(StringComparer.OrdinalIgnoreCase);
        for (var i = 0; i < args.Length; i++)
        {
            if (!args[i].StartsWith("--", StringComparison.Ordinal))
            {
                continue;
            }
            if (i + 1 < args.Length && !args[i + 1].StartsWith("--", StringComparison.Ordinal))
            {
                d[args[i]] = args[i + 1];
                i++;
            }
            else
            {
                d[args[i]] = "1";
            }
        }
        return d;
    }

    private static string Get(Dictionary<string, string> d, string key, string def = "")
        => d.TryGetValue(key, out var v) && v.Length > 0 ? v : def;

    private static int GetInt(Dictionary<string, string> d, string key, int def)
        => d.TryGetValue(key, out var v) && int.TryParse(v, out var n) ? n : def;
}
