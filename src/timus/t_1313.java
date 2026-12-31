package timus;
import java.io.*;
public class t_1313 {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) a[i][j] = fs.nextInt();
        }
        System.out.println(solve(n, a));
    }

    static String solve(int n, int[][] a) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int s = 0; s <= 2 * n - 2; s++) {
            int iFrom = Math.min(n - 1, s);
            int iTo = Math.max(0, s - (n - 1));
            for (int i = iFrom; i >= iTo; i--) {
                int j = s - i;
                if (!first) sb.append(' ');
                sb.append(a[i][j]);
                first = false;
            }
        }
        return sb.toString();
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
