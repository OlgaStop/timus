package timus;
import java.io.*;

public class t_1246 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        long[] x = new long[n];
        long[] y = new long[n];
        for (int i = 0; i < n; i++) {
            x[i] = fs.nextLong();
            y[i] = fs.nextLong();
        }
        System.out.println(isCw(x, y) ? "cw" : "ccw");
    }

    static boolean isCw(long[] x, long[] y) {
        int n = x.length;
        long area2 = 0;
        for (int i = 0; i < n; i++) {
            int j = (i + 1 == n) ? 0 : i + 1;
            area2 += x[i] * y[j] - x[j] * y[i];
        }
        return area2 < 0;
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
            return (int) nextLong();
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
