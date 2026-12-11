// [realdelay patch] 节点模型与清单解析（vless URI / IP+模板）。

namespace v2rayN.Desktop;

internal static partial class RealdelayCli
{
    private sealed class RlNode
    {
        public string Ip = "";
        public int Port = 443;
        public string Uuid = "";
        public string Security = "tls";
        public string Network = "ws";
        public string Sni = "";
        public string Host = "";
        public string Path = "/";
        public string Fp = "";
        public string Alpn = "";
    }

    private sealed class RlRow(RlNode node, int rounds)
    {
        public RlNode N { get; } = node;
        public int[] Ms { get; } = new int[rounds];
    }

    private static List<RlNode> LoadNodes(string file, string templateFile, int limit)
    {
        var template = "";
        if (!string.IsNullOrEmpty(templateFile) && System.IO.File.Exists(templateFile))
        {
            template = System.IO.File.ReadAllLines(templateFile)
                .FirstOrDefault(x => x.Contains("://"))?.Trim() ?? "";
        }

        var list = new List<RlNode>();
        var seen = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
        foreach (var raw in System.IO.File.ReadAllLines(file))
        {
            var line = raw.Trim();
            if (line.Length == 0 || line.StartsWith('#'))
            {
                continue;
            }

            RlNode? n = null;
            if (line.Contains("://"))
            {
                n = ParseUri(line);
            }
            else if (template.Length > 0)
            {
                n = ParseUri(template.Replace("{IP}", line, StringComparison.Ordinal));
            }

            if (n == null || !seen.Add(n.Ip + ":" + n.Port))
            {
                continue;
            }

            list.Add(n);
            if (limit > 0 && list.Count >= limit)
            {
                break;
            }
        }
        return list;
    }

    private static RlNode? ParseUri(string uri)
    {
        try
        {
            var s = uri[(uri.IndexOf("://", StringComparison.Ordinal) + 3)..];
            var hash = s.IndexOf('#');
            if (hash >= 0)
            {
                s = s[..hash];
            }

            var query = "";
            var qIdx = s.IndexOf('?');
            if (qIdx >= 0)
            {
                query = s[(qIdx + 1)..];
                s = s[..qIdx];
            }

            var at = s.LastIndexOf('@');
            if (at < 0)
            {
                return null;
            }

            var hostPort = s[(at + 1)..];
            var colon = hostPort.LastIndexOf(':');
            if (colon < 0 || !int.TryParse(hostPort[(colon + 1)..], out var port) || port <= 0)
            {
                return null;
            }

            var q = new Dictionary<string, string>(StringComparer.OrdinalIgnoreCase);
            foreach (var kv in query.Split('&', StringSplitOptions.RemoveEmptyEntries))
            {
                var eq = kv.IndexOf('=');
                if (eq > 0)
                {
                    q[Uri.UnescapeDataString(kv[..eq])] = Uri.UnescapeDataString(kv[(eq + 1)..]);
                }
            }

            var net = q.GetValueOrDefault("type", "raw");
            return new RlNode
            {
                Ip = hostPort[..colon].Trim('[', ']'),
                Port = port,
                Uuid = Uri.UnescapeDataString(s[..at]),
                Security = q.GetValueOrDefault("security", "none"),
                Network = net == "tcp" ? "raw" : net,
                Sni = q.GetValueOrDefault("sni", ""),
                Host = q.GetValueOrDefault("host", ""),
                Path = q.GetValueOrDefault("path", "/"),
                Fp = q.GetValueOrDefault("fp", ""),
                Alpn = q.GetValueOrDefault("alpn", ""),
            };
        }
        catch
        {
            return null;
        }
    }
}
