package timus;
import java.io.*;
import java.util.*;
public class t_1204 {
    public static void main(String[] args) throws IOException {
        List<Integer> primes = buildPrimes();
        FastScanner fs = new FastScanner(System.in);
        int k = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int t = 0; t < k; t++) {
            long n = fs.nextLong();
            long[] res = solve(n, primes);
            out.append("0 1 ").append(res[0]).append(' ').append(res[1]).append('\n');
        }
        System.out.print(out);
    }

    static List<Integer> buildPrimes() {
        final int LIM = 31623;
        boolean[] comp = new boolean[LIM + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= LIM; i++) {
            if (!comp[i]) {
                primes.add(i);
                if ((long) i * i <= LIM) {
                    for (int j = i * i; j <= LIM; j += i) comp[j] = true;
                }
            }
        }
        return primes;
    }

    /** Возвращает два нетривиальных идемпотента {lo, hi} (lo < hi) по модулю n = p*q. */
    static long[] solve(long n, List<Integer> primes) {
        long p = 0;
        for (int pr : primes) {
            if ((long) pr * pr > n) break;
            if (n % pr == 0) { p = pr; break; }
        }
        long q = n / p;

        long x1 = (p * modInverse(p % q, q)) % n; // 0 mod p, 1 mod q
        long x2 = (q * modInverse(q % p, p)) % n; // 1 mod p, 0 mod q
        return new long[]{Math.min(x1, x2), Math.max(x1, x2)};
    }

    static long modInverse(long a, long mod) {
        long b = mod, u = 1, v = 0;
        while (b != 0) {
            long t = a / b;
            a -= t * b; long tmp = a; a = b; b = tmp;
            u -= t * v; long tmp2 = u; u = v; v = tmp2;
        }
        u %= mod;
        if (u < 0) u += mod;
        return u;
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
                if (c == -1) return 0;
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
