package timus;
import java.io.*;
import java.math.BigInteger;
public class t_1387 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        System.out.println(solve(n));
    }

    static BigInteger solve(int n) {
        if (n <= 1) return BigInteger.ONE;
        BigInteger[] a = new BigInteger[n + 1];
        BigInteger[] b = new BigInteger[n + 1];
        for (int i = 0; i <= n; i++) {
            a[i] = BigInteger.ZERO;
            // вклад делителя 1: 1 * a(1) = 1 в каждом b[k]
            b[i] = (i >= 1) ? BigInteger.ONE : BigInteger.ZERO;
        }
        a[1] = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            BigInteger sum = BigInteger.ZERO;
            for (int k = 1; k < i; k++) {
                sum = sum.add(b[k].multiply(a[i - k]));
            }
            a[i] = sum.divide(BigInteger.valueOf(i - 1));
            BigInteger di = BigInteger.valueOf(i).multiply(a[i]);
            for (int k = i; k <= n; k += i) {
                b[k] = b[k].add(di);
            }
        }
        return a[n];
    }
}
