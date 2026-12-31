package timus;
import java.io.*;
import java.util.*;
/**
 * 1028. Звёзды (Timus Online Judge)
 * Поиск по двоичному дереву Фенвика по координате X.
 * Звёзды уже отсортированы по Y (а при равных Y — по X), поэтому уровень
 * очередной звезды = число уже обработанных звёзд с X' <= X.
 */
public class t_1028 {
    static final int MAX_X = 32000;

    public static void main(String[] args) throws IOException {
        DataInput in = new DataInput(System.in);
        StringBuilder out = new StringBuilder();

        int n = in.nextInt();
        int[] bit = new int[MAX_X + 2]; // Фенвик, индексы 1..MAX_X+1
        int[] levelCount = new int[n];

        for (int i = 0; i < n; i++) {
            int x = in.nextInt();
            int y = in.nextInt();
            int idx = x + 1;             // сдвиг на 1: координата 0 -> индекс 1

            int cnt = 0;                 // запрос префиксной суммы [1..idx]
            for (int p = idx; p > 0; p -= p & -p) cnt += bit[p];
            levelCount[cnt]++;

            for (int p = idx; p <= MAX_X + 1; p += p & -p) bit[p]++;
        }
        for (int i = 0; i < n; i++) out.append(levelCount[i]).append('\n');
        System.out.print(out);
    }
    /** Быстрое чтение целых чисел из stdin. */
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
            int sign = 1;
            if (c == '-') { sign = -1; c = read(); }
            int v = 0;
            while (c > ' ') {
                v = v * 10 + (c - '0');
                c = read();
            }
            return v * sign;
        }
    }
}
