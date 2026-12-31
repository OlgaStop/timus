package timus;
import java.io.*;

public class t_1194 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int k = fs.nextInt(); // количество супружеских пар на ответ не влияет

        int[] size = new int[4 * n + 10]; // групп не больше 2N
        size[1] = n;
        long ans = 0;

        while (true) {
            int g = fs.nextInt();
            if (g == Integer.MIN_VALUE) break;
            int c = fs.nextInt();

            ans += comb2(size[g]);
            for (int j = 0; j < c; j++) {
                int id = fs.nextInt();
                int s = fs.nextInt();
                size[id] = s;
                ans -= comb2(s);
            }
        }
        System.out.println(ans);
    }

    static long comb2(long x) {
        return x * (x - 1) / 2;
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
