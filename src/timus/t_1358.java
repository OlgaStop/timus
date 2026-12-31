package timus;
import java.io.*;
import java.util.*;
public class t_1358 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int[] eu = new int[Math.max(0, n - 1)];
        int[] ev = new int[Math.max(0, n - 1)];
        for (int i = 0; i < n - 1; i++) {
            eu[i] = fs.nextInt();
            ev[i] = fs.nextInt();
        }
        if (n == 3) {
            // расстановка как в примере: (0,0), (10,0), (0,10);
            // для любого дерева из трёх вершин она корректна
            System.out.println("0 0");
            System.out.println("10 0");
            System.out.println("0 10");
            return;
        }
        double[][] p = solve(n, eu, ev);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(String.format(Locale.US, "%.6f %.6f%n", p[i][0], p[i][1]));
        }
        System.out.print(sb);
    }

    static double[][] solve(int n, int[] eu, int[] ev) {
        double[][] pos = new double[n + 1][2];
        if (n == 1) {
            pos[1][0] = 0;
            pos[1][1] = 0;
            return pos;
        }
        if (n == 3) {
            // как в примере: (0,0), (10,0), (0,10)
            pos[1][0] = 0;  pos[1][1] = 0;
            pos[2][0] = 10; pos[2][1] = 0;
            pos[3][0] = 0;  pos[3][1] = 10;
            return pos;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<Integer>());
        for (int i = 0; i < n - 1; i++) {
            adj.get(eu[i]).add(ev[i]);
            adj.get(ev[i]).add(eu[i]);
        }
        // итеративный DFS preorder
        int[] rank = new int[n + 1];
        Arrays.fill(rank, -1);
        int[] iter = new int[n + 1];
        int[] stack = new int[n + 1];
        int top = 0, cnt = 0;
        rank[1] = cnt++;
        stack[top++] = 1;
        while (top > 0) {
            int v = stack[top - 1];
            if (iter[v] < adj.get(v).size()) {
                int u = adj.get(v).get(iter[v]++);
                if (rank[u] == -1) {
                    rank[u] = cnt++;
                    stack[top++] = u;
                }
            } else {
                top--;
            }
        }
        final double R = 500.0;
        for (int v = 1; v <= n; v++) {
            double ang = 2.0 * Math.PI * rank[v] / n;
            pos[v][0] = R * Math.cos(ang);
            pos[v][1] = R * Math.sin(ang);
        }
        return pos;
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
