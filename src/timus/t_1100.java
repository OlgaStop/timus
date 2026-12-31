package timus;
import java.io.*;
import java.util.*;

/**
 * 1100. Таблица результатов (Timus Online Judge)
 * Пузырьковая сортировка устойчива: команды с равным M сохраняют исходный
 * порядок. M лежит в 0..100, поэтому делаем устойчивую сортировку подсчётом
 * по убыванию M за O(N).
 */
public class t_1100 {
    public static void main(String[] args) throws IOException {
        DataInput in = new DataInput(System.in);
        int n = in.nextInt();

        int[] id = new int[n];
        int[] m = new int[n];
        int[] cnt = new int[101];

        for (int i = 0; i < n; i++) {
            id[i] = in.nextInt();
            m[i] = in.nextInt();
            cnt[m[i]]++;
        }

        // start[v] — куда попадёт первая команда с M = v в массиве order
        int[] start = new int[101];
        int acc = 0;
        for (int v = 0; v <= 100; v++) {
            start[v] = acc;
            acc += cnt[v];
        }
        int[] cur = start.clone();
        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[cur[m[i]]++] = i; // устойчиво: по возрастанию исходного i

        StringBuilder sb = new StringBuilder(n * 12);
        for (int v = 100; v >= 0; v--) {
            int to = start[v] + cnt[v];
            for (int k = start[v]; k < to; k++) {
                int i = order[k];
                sb.append(id[i]).append(' ').append(v).append('\n');
            }
        }
        System.out.print(sb);

        // (DataInput ниже)
        in.closeQuietly();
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

        void closeQuietly() {
            try { is.close(); } catch (IOException ignored) { }
        }
    }
}
