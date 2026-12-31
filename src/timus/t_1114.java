package timus;
import java.io.*;
import java.math.BigInteger;

/**
 * 1114. Коробки (Timus Online Judge)
 * Шары каждого цвета распределяются независимо. Красные: A одинаковых шаров
 * по N различимым коробкам, часть шаров можно не класть — это число сочетаний
 * с повторениями из N по A, равное C(A+N, N). Для синих аналогично C(B+N, N).
 * Ответ = C(A+N, N) * C(B+N, N). Максимум ~1.06e19 > Long.MAX -> BigInteger.
 */
public class t_1114 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        String[] parts = line.trim().split("\\s+");
        int n = Integer.parseInt(parts[0]);
        int a = Integer.parseInt(parts[1]);
        int b = Integer.parseInt(parts[2]);

        BigInteger ans = binom(a + n, n).multiply(binom(b + n, n));
        System.out.println(ans);
    }

    static BigInteger binom(int n, int k) {
        if (k < 0 || k > n) return BigInteger.ZERO;
        k = Math.min(k, n - k);
        BigInteger res = BigInteger.ONE;
        for (int i = 1; i <= k; i++) {
            res = res.multiply(BigInteger.valueOf(n - k + i)).divide(BigInteger.valueOf(i));
        }
        return res;
    }
}
