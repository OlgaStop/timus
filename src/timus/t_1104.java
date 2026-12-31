package timus;
import java.io.*;

/**
 * 1104. Не спрашивай даму о возрасте (Timus Online Judge)
 * В k-ичной системе k ≡ 1 (mod k-1), поэтому значение числа по модулю k-1
 * равно сумме его цифр (в десятичных значениях). Значит условие
 * «число делится на k-1» равносильно «сумма цифр делится на k-1».
 * Дополнительно все цифры должны быть < k, т.е. k > максимальной цифры.
 * Перебираем k от 2 до 36.
 */
public class t_1104 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();

        long sum = 0;
        int maxDigit = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int v;
            if (c >= '0' && c <= '9') v = c - '0';
            else if (c >= 'A' && c <= 'Z') v = 10 + (c - 'A');
            else continue; // пробелы/переводы строк, если есть
            sum += v;
            if (v > maxDigit) maxDigit = v;
        }

        int kFrom = Math.max(2, maxDigit + 1);
        for (int k = kFrom; k <= 36; k++) {
            if (sum % (k - 1) == 0) {
                System.out.println(k);
                return;
            }
        }
        System.out.println("No solution.");
    }
}
