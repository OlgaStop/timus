package timus;
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class t_1343 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int k = sc.nextInt();
        StringBuilder pref = new StringBuilder();
        while (pref.length() < k && sc.hasNext()) {
            String t = sc.next();
            for (int i = 0; i < t.length() && pref.length() < k; i++) {
                char c = t.charAt(i);
                if (c >= '0' && c <= '9') pref.append(c);
            }
        }
        String res = solve(k, pref.toString());
        System.out.println(res);
    }

    static String solve(int k, String prefix) {
        if (k == 0) return "100000000003";
        long baseVal = Long.parseLong(prefix);
        long free = 1;
        for (int i = 0; i < 12 - k; i++) free *= 10;
        long base = baseVal * free;
        long upper = base + free;
        for (long cand = base; cand < upper; cand++) {
            if (isPrime(cand)) {
                String s = Long.toString(cand);
                StringBuilder sb = new StringBuilder();
                for (int i = s.length(); i < 12; i++) sb.append('0');
                sb.append(s);
                return sb.toString();
            }
        }
        return "";
    }

    static boolean isPrime(long n) {
        if (n < 2) return false;
        int[] small = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};
        for (int p : small) {
            if (n == p) return true;
            if (n % p == 0) return false;
        }
        long d = n - 1;
        int s = 0;
        while ((d & 1) == 0) { d >>= 1; s++; }
        BigInteger bn = BigInteger.valueOf(n);
        BigInteger nMinus1 = bn.subtract(BigInteger.ONE);
        int[] bases = {2, 3, 5, 7, 11, 13};
        for (int a : bases) {
            if (a >= n) continue;
            BigInteger x = BigInteger.valueOf(a).modPow(BigInteger.valueOf(d), bn);
            if (x.equals(BigInteger.ONE) || x.equals(nMinus1)) continue;
            boolean composite = true;
            for (int r = 1; r < s; r++) {
                x = x.multiply(x).mod(bn);
                if (x.equals(nMinus1)) { composite = false; break; }
            }
            if (composite) return false;
        }
        return true;
    }
}