package timus;
import java.io.*;
public class t_1228 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        long s = fs.nextLong();
        long[] d = new long[n];
        for (int i = 0; i < n; i++) d[i] = fs.nextLong();

        long[] k = solve(n, s, d);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(k[i]);
        }
        System.out.println(sb);
    }

    static long[] solve(int n, long s, long[] d) {
        long[] k = new long[n];
        k[0] = s / d[0] - 1;
        for (int j = 1; j < n; j++) k[j] = d[j - 1] / d[j] - 1;
        return k;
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
