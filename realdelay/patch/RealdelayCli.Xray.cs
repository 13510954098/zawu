// [realdelay patch] xray 配置生成、内核进程管理与真延迟探测。

namespace v2rayN.Desktop;

internal static partial class RealdelayCli
{
    private static void BuildConfig(IReadOnlyList<RlRow> rows, int portBase, string cfgPath)
    {
        var inbounds = new System.Text.Json.Nodes.JsonArray();
        var outbounds = new System.Text.Json.Nodes.JsonArray();
        var rules = new System.Text.Json.Nodes.JsonArray();

        for (var i = 0; i < rows.Count; i++)
        {
            var n = rows[i].N;
            var tagIn = "in" + i;
            var tagOut = "out" + i;

            inbounds.Add(new System.Text.Json.Nodes.JsonObject
            {
                ["tag"] = tagIn,
                ["listen"] = "127.0.0.1",
                ["port"] = portBase + i,
                ["protocol"] = "socks",
                ["settings"] = new System.Text.Json.Nodes.JsonObject { ["auth"] = "noauth", ["udp"] = false },
            });

            var net = string.IsNullOrEmpty(n.Network) ? "raw" : n.Network;
            var stream = new System.Text.Json.Nodes.JsonObject { ["network"] = net };

            if (string.Equals(n.Security, "tls", StringComparison.OrdinalIgnoreCase))
            {
                var tls = new System.Text.Json.Nodes.JsonObject();
                if (!string.IsNullOrEmpty(n.Sni))
                {
                    tls["serverName"] = n.Sni;
                }
                if (!string.IsNullOrEmpty(n.Fp))
                {
                    tls["fingerprint"] = n.Fp;
                }
                if (!string.IsNullOrEmpty(n.Alpn))
                {
                    var alpn = new System.Text.Json.Nodes.JsonArray();
                    foreach (var s in n.Alpn.Split(',', StringSplitOptions.RemoveEmptyEntries))
                    {
                        alpn.Add(s.Trim());
                    }
                    tls["alpn"] = alpn;
                }
                stream["security"] = "tls";
                stream["tlsSettings"] = tls;
            }

            if (net == "ws")
            {
                var ws = new System.Text.Json.Nodes.JsonObject
                {
                    ["path"] = string.IsNullOrEmpty(n.Path) ? "/" : n.Path,
                };
                if (!string.IsNullOrEmpty(n.Host))
                {
                    ws["headers"] = new System.Text.Json.Nodes.JsonObject { ["Host"] = n.Host };
                }
                stream["wsSettings"] = ws;
            }

            outbounds.Add(new System.Text.Json.Nodes.JsonObject
            {
                ["tag"] = tagOut,
                ["protocol"] = "vless",
                ["settings"] = new System.Text.Json.Nodes.JsonObject
                {
                    ["vnext"] = new System.Text.Json.Nodes.JsonArray
                    {
                        new System.Text.Json.Nodes.JsonObject
                        {
                            ["address"] = n.Ip,
                            ["port"] = n.Port,
                            ["users"] = new System.Text.Json.Nodes.JsonArray
                            {
                                new System.Text.Json.Nodes.JsonObject
                                {
                                    ["id"] = n.Uuid,
                                    ["encryption"] = "none",
                                    ["level"] = 0,
                                },
                            },
                        },
                    },
                },
                ["streamSettings"] = stream,
            });

            rules.Add(new System.Text.Json.Nodes.JsonObject
            {
                ["type"] = "field",
                ["inboundTag"] = new System.Text.Json.Nodes.JsonArray { tagIn },
                ["outboundTag"] = tagOut,
            });
        }

        var root = new System.Text.Json.Nodes.JsonObject
        {
            ["log"] = new System.Text.Json.Nodes.JsonObject { ["loglevel"] = "error" },
            ["inbounds"] = inbounds,
            ["outbounds"] = outbounds,
            ["routing"] = new System.Text.Json.Nodes.JsonObject
            {
                ["domainStrategy"] = "AsIs",
                ["rules"] = rules,
            },
        };

        System.IO.File.WriteAllText(cfgPath, root.ToJsonString(), new UTF8Encoding(false));
    }

    private static System.Diagnostics.Process StartXray(string xray, string cfgPath, string workDir)
    {
        var psi = new System.Diagnostics.ProcessStartInfo
        {
            FileName = xray,
            WorkingDirectory = workDir,
            RedirectStandardOutput = true,
            RedirectStandardError = true,
            UseShellExecute = false,
        };
        psi.ArgumentList.Add("run");
        psi.ArgumentList.Add("-c");
        psi.ArgumentList.Add(cfgPath);
        psi.Environment["XRAY_LOCATION_ASSET"] = System.IO.Path.GetDirectoryName(xray) ?? ".";

        var proc = System.Diagnostics.Process.Start(psi)
                   ?? throw new InvalidOperationException("xray 启动失败");
        proc.ErrorDataReceived += (_, e) =>
        {
            if (!string.IsNullOrEmpty(e.Data))
            {
                Console.Error.WriteLine("[xray] " + e.Data);
            }
        };
        proc.OutputDataReceived += (_, _) => { };
        proc.BeginErrorReadLine();
        proc.BeginOutputReadLine();
        return proc;
    }

    private static async Task<bool> WaitReadyAsync(int port, int timeoutMs)
    {
        var deadline = Environment.TickCount64 + timeoutMs;
        while (Environment.TickCount64 < deadline)
        {
            try
            {
                using var tcp = new System.Net.Sockets.TcpClient();
                var connect = tcp.ConnectAsync("127.0.0.1", port);
                var done = await Task.WhenAny(connect, Task.Delay(600)).ConfigureAwait(false);
                if (done == connect && connect.IsCompletedSuccessfully)
                {
                    return true;
                }
            }
            catch
            {
                // ignore
            }
            await Task.Delay(250).ConfigureAwait(false);
        }
        return false;
    }

    private static async Task<int> PingAsync(System.Net.Http.HttpClient client, string url)
    {
        var sw = System.Diagnostics.Stopwatch.StartNew();
        try
        {
            using var resp = await client
                .GetAsync(url, System.Net.Http.HttpCompletionOption.ResponseHeadersRead)
                .ConfigureAwait(false);
            sw.Stop();
            return (int)sw.ElapsedMilliseconds;
        }
        catch
        {
            return 0;
        }
    }
}
