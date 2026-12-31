package timus;
import java.io.*;
import java.util.*;
public class t_1200 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        StringTokenizer st = new StringTokenizer(line);
        long a = parseCents(st.nextToken());
        long b = parseCents(st.nextToken());
        int k = Integer.parseInt(br.readLine().trim());

        long[] res = solve(a, b, k);
        System.out.println(fmt(res[0]));
        System.out.println(res[1] + " " + res[2]);
    }

    /** Возвращает {максимальная прибыль в копейках, рога x, копыта y}. */
    static long[] solve(long a, long b, int k) {
        long bestP = Long.MIN_VALUE;
        int bx = 0, by = 0;

        int f = (int) Math.floorDiv(b, 200L); // floor(B/200) в копейках
        for (int x = 0; x <= k; x++) {
            int maxY = k - x;
            int[] cand = { clamp(f, 0, maxY), clamp(f + 1, 0, maxY), 0, maxY };
            long bestForX = Long.MIN_VALUE;
            int bestY = 0;
            for (int y : cand) {
                long p = a * x + b * y - 100L * ((long) x * x + (long) y * y);
                if (p > bestForX || (p == bestForX && y < bestY)) {
                    bestForX = p;
                    bestY = y;
                }
            }
            if (bestForX > bestP || (bestForX == bestP && (x < bx || (x == bx && bestY < by)))) {
                bestP = bestForX;
                bx = x;
                by = bestY;
            }
        }
        return new long[]{bestP, bx, by};
    }

    static int clamp(int v, int lo, int hi) {
        return v < lo ? lo : (v > hi ? hi : v);
    }

    static long parseCents(String s) {
        s = s.trim();
        boolean neg = false;
        if (s.startsWith("-")) { neg = true; s = s.substring(1); }
        else if (s.startsWith("+")) s = s.substring(1);
        int dot = s.indexOf('.');
        long whole, frac;
        if (dot < 0) {
            whole = Long.parseLong(s);
            frac = 0;
        } else {
            whole = dot == 0 ? 0 : Long.parseLong(s.substring(0, dot));
            String t = s.substring(dot + 1);
            while (t.length() < 2) t += "0";
            if (t.length() > 2) t = t.substring(0, 2);
            frac = Long.parseLong(t);
        }
        long v = whole * 100 + frac;
        return neg ? -v : v;
    }

    static String fmt(long cents) {
        boolean neg = cents < 0;
        long v = Math.abs(cents);
        String s = (v / 100) + "." + (v % 100 < 10 ? "0" : "") + (v % 100);
        return (neg ? "-" : "") + s;
    }
}
