package timus;
import java.io.*;

public class t_1123 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();
        if (s.isEmpty()) return;

        int n = s.length();
        char[] p = s.toCharArray();

        // зеркалим первую половину
        for (int i = 0; i < n / 2; i++) p[n - 1 - i] = p[i];

        // сравниваем палиндром с исходным числом
        boolean ge = true;
        for (int i = 0; i < n; i++) {
            if (p[i] != s.charAt(i)) { ge = p[i] > s.charAt(i); break; }
        }

        if (ge) {
            System.out.println(new String(p));
            return;
        }

        // увеличиваем первую половину на 1
        int half = (n + 1) / 2;
        int i = half - 1;
        while (i >= 0 && p[i] == '9') { p[i] = '0'; i--; }

        if (i < 0) {
            // переполнение: например, 999 -> 1001 (для n-значного числа
            // возможно только при ведущих нулях, но обрабатываем на всякий случай)
            StringBuilder sb = new StringBuilder(n + 2);
            sb.append('1');
            for (int t = 0; t < n - 1; t++) sb.append('0');
            sb.append('1');
            System.out.println(sb);
            return;
        }

        p[i]++;
        for (int j = i + 1; j < half; j++) p[j] = '0';
        for (int j = 0; j < n / 2; j++) p[n - 1 - j] = p[j];

        System.out.println(new String(p));
    }
}
