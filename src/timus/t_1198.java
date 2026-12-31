package timus;
import java.io.*;

public class t_1198 {
    static int n;
    static long[][] adj, rev; // матрицы смежности по битам: ~0.5 МБ каждая
    static boolean[] vis;

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        n = fs.nextInt();
        int words = (n >> 6) + 1;
        adj = new long[n + 1][words];
        rev = new long[n + 1][words];

        for (int i = 1; i <= n; i++) {
            while (true) {
                int x = fs.nextInt();
                if (x == 0) break;
                adj[i][x >> 6] |= 1L << (x & 63);
                rev[x][i >> 6] |= 1L << (i & 63);
            }
        }

        vis = new boolean[n + 1];
        int cand = 1;
        for (int v = 1; v <= n; v++) {
            if (!vis[v]) {
                dfs(v, adj);
                cand = v;
            }
        }

        vis = new boolean[n + 1];
        dfs(cand, adj);
        for (int v = 1; v <= n; v++) {
            if (!vis[v]) { // материнской вершины нет
                System.out.println(0);
                return;
            }
        }

        vis = new boolean[n + 1];
        dfs(cand, rev);

        StringBuilder sb = new StringBuilder();
        for (int v = 1; v <= n; v++) if (vis[v]) sb.append(v).append(' ');
        sb.append(0);
        System.out.println(sb);
    }

    static void dfs(int v, long[][] g) {
        vis[v] = true;
        long[] row = g[v];
        for (int w = 0; w < row.length; w++) {
            long bits = row[w];
            while (bits != 0) {
                int b = Long.numberOfTrailingZeros(bits);
                bits &= bits - 1;
                int u = (w << 6) + b;
                if (!vis[u]) dfs(u, g);
            }
        }
    }

    static class FastScanner {
        private final InputStream is;
        private final byte[] buf = new byte[1 << 16];
        private int pos = 0, len = 0;

        FastScanner(InputStream is) { this.is = is; }

        private int read() throws IOException {
            if (pos >= len) {
                len = is.read(buf);
                pos = 0;
                if (len <= 0) return -1;
            }
            return buf[pos++];
        }

        int nextInt() throws IOException {
            int c = read();
            while (c <= ' ') {
                if (c == -1) return Integer.MIN_VALUE;
                c = read();
            }
            int v = 0;
            while (c > ' ') {
                v = v * 10 + (c - '0');
                c = read();
            }
            return v;
        }
    }
}
