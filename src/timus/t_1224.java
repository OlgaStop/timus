package timus;
import java.io.*;
public class t_1224 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        long n = fs.nextLong();
        long m = fs.nextLong();
        System.out.println(turns(n, m));
    }

    static long turns(long n, long m) {
        long a = Math.min(n, m);
        long layers = (a + 1) / 2;
        long segsBefore = 4 * (layers - 1);

        long lastSegs;
        if (n <= m) {                 // строк не больше, чем столбцов
            lastSegs = (n % 2 == 1) ? 1 : 3;
        } else {                      // столбцов меньше, чем строк
            lastSegs = (m % 2 == 1) ? 2 : 4;
        }
        return segsBefore + lastSegs - 1;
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

        long nextLong() throws IOException {
            int c = read();
            while (c <= ' ') {
                if (c == -1) return Long.MIN_VALUE;
                c = read();
            }
            int sign = 1;
            if (c == '-') { sign = -1; c = read(); }
            long v = 0;
            while (c > ' ') {
                v = v * 10 + (c - '0');
                c = read();
            }
            return v * sign;
        }
    }
}
