package timus;
import java.io.*;
import java.util.*;

/**
 * 1106. Две команды (Timus Online Judge)
 * Красим вершины в два цвета по чётности расстояния в BFS от корня каждой
 * компоненты связности. У любой вершины есть сосед на предыдущем уровне,
 * а у корня есть хотя бы один друг (по условию), поэтому в обеих командах
 * у каждого участника найдётся друг в другой команде.
 */
public class t_1106 {
    public static void main(String[] args) throws IOException {
        DataInput in = new DataInput(System.in);
        int n = in.nextInt();

        List<List<Integer>> adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int i = 1; i <= n; i++) {
            while (true) {
                int a = in.nextInt();
                if (a == 0) break;
                adj.get(i).add(a);
                adj.get(a).add(i); // страховка на случай несимметричного ввода
            }
        }

        int[] color = new int[n + 1]; // 0 — не покрашена, 1 и 2 — команды
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int s = 1; s <= n; s++) {
            if (color[s] != 0) continue;
            if (adj.get(s).isEmpty()) { // участник без друзей — разделить нельзя
                System.out.println(0);
                return;
            }
            color[s] = 1;
            q.add(s);
            while (!q.isEmpty()) {
                int v = q.poll();
                for (int u : adj.get(v)) {
                    if (color[u] == 0) {
                        color[u] = 3 - color[v];
                        q.add(u);
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        for (int i = 1; i <= n; i++) if (color[i] == 1) cnt++;
        if (cnt == 0 || cnt == n) {
            System.out.println(0);
            return;
        }
        sb.append(cnt).append('\n');
        boolean first = true;
        for (int i = 1; i <= n; i++) {
            if (color[i] == 1) {
                if (!first) sb.append(' ');
                sb.append(i);
                first = false;
            }
        }
        sb.append('\n');
        System.out.print(sb);
    }

    static class DataInput {
        private final InputStream is;
        private final byte[] buf = new byte[1 << 16];
        private int pos = 0, len = 0;

        DataInput(InputStream is) { this.is = is; }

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
