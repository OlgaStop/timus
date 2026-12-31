package timus;
import java.io.*;
import java.math.BigInteger;
import java.util.*;

/**
 * 1036. Счастливые билеты (Timus Online Judge)
 * Пусть S — заданная сумма цифр всего билета. У счастливого билета суммы
 * половин равны, значит каждая половина в сумме даёт ровно S/2.
 * Половины независимы, поэтому ответ = dp[S/2]^2, где dp[s] — число
 * N-значных строк (с ведущими нулями) с суммой цифр s.
 * Ответ не помещается в 64 бита -> BigInteger.
 */
public class t_1036 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int sum = Integer.parseInt(st.nextToken());

        // Сумма цифр одной половины не может превышать 9*N
        if (sum % 2 != 0 || sum / 2 > 9 * n) {
            System.out.println(0);
            return;
        }
        int target = sum / 2;

        BigInteger[] dp = new BigInteger[9 * n + 1];
        Arrays.fill(dp, BigInteger.ZERO);
        dp[0] = BigInteger.ONE;

        for (int len = 1; len <= n; len++) {
            BigInteger[] next = new BigInteger[9 * n + 1];
            Arrays.fill(next, BigInteger.ZERO);
            int maxOld = 9 * (len - 1);
            for (int s = 0; s <= maxOld; s++) {
                if (dp[s].signum() == 0) continue;
                for (int d = 0; d <= 9; d++) {
                    next[s + d] = next[s + d].add(dp[s]);
                }
            }
            dp = next;
        }

        BigInteger ans = dp[target].multiply(dp[target]);
        System.out.println(ans);
    }
}
