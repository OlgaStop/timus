package timus;
import java.io.*;
import java.util.*;

public class t_1304 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long u = parse100(st.nextToken());
        long v = parse100(st.nextToken());
        long w = parse100(st.nextToken());
        int n = Integer.parseInt(br.readLine().trim());
        long[][] pts = new long[n][3];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            pts[i][0] = parse100(st.nextToken());
            pts[i][1] = parse100(st.nextToken());
            pts[i][2] = parse100(st.nextToken());
        }

        long vol = solve(u, v, w, pts); // в единицах 10^-6
        long cents = (vol + 5000) / 10000; // округление до сотых (half-up)
        System.out.println((cents / 100) + "." + (cents % 100 < 10 ? "0" : "") + (cents % 100));
    }

    static long parse100(String s) {
        s = s.trim();
        boolean neg = s.startsWith("-");
        if (neg) s = s.substring(1);
        int dot = s.indexOf('.');
        long whole, frac;
        if (dot < 0) {
            whole = Long.parseLong(s);
            frac = 0;
        } else {
            String a = s.substring(0, dot);
            whole = a.isEmpty() ? 0 : Long.parseLong(a);
            String b = s.substring(dot + 1);
            while (b.length() < 2) b += "0";
            if (b.length() > 2) b = b.substring(0, 2);
            frac = Long.parseLong(b);
        }
        long val = whole * 100 + frac;
        return neg ? -val : val;
    }

    /** Максимальный объём пустого параллелепипеда в единицах 10^-6 (координаты в сотых). */
    static long solve(long u, long v, long w, long[][] pts) {
        long[] xs = new long[pts.length + 2];
        int kx = 0;
        xs[kx++] = 0;
        xs[kx++] = u;
        for (long[] p : pts) if (p[0] > 0 && p[0] < u) xs[kx++] = p[0];
        Arrays.sort(xs, 0, kx);
        int m = 0;
        for (int i = 0; i < kx; i++) if (i == 0 || xs[i] != xs[i - 1]) xs[m++] = xs[i];
        kx = m;

        long best = 0;
        List<long[]> act = new ArrayList<>();
        for (int a = 0; a < kx; a++) {
            for (int b = a + 1; b < kx; b++) {
                long dx = xs[b] - xs[a];
                if (dx * v * w <= best) continue; // верхняя оценка объёма
                act.clear();
                for (long[] p : pts) {
                    if (p[0] > xs[a] && p[0] < xs[b] && p[1] > 0 && p[1] < v && p[2] > 0 && p[2] < w) {
                        act.add(new long[]{p[1], p[2]});
                    }
                }
                long area = solve2D(v, w, act);
                long vol = dx * area;
                if (vol > best) best = vol;
            }
        }
        return best;
    }

    /** Максимальная площадь пустого прямоугольника в [0,v]x[0,w] (точки на границе допустимы). */
    static long solve2D(long v, long w, List<long[]> act) {
        int cnt = act.size();
        if (cnt == 0) return v * w;
        long[] Y = new long[cnt + 2];
        long[] Z = new long[cnt + 2];
        Y[0] = 0; Z[0] = 0;
        Y[cnt + 1] = v; Z[cnt + 1] = w;
        for (int i = 0; i < cnt; i++) {
            Y[i + 1] = act.get(i)[0];
            Z[i + 1] = act.get(i)[1];
        }
        Arrays.sort(Y, 1, cnt + 1);
        Arrays.sort(Z, 1, cnt + 1);
        int k = cnt + 2;
        int[] zAtY = new int[k];
        Arrays.fill(zAtY, -1);
        for (int i = 0; i < cnt; i++) {
            int yi = Arrays.binarySearch(Y, 1, cnt + 1, act.get(i)[0]);
            int zi = Arrays.binarySearch(Z, 1, cnt + 1, act.get(i)[1]);
            zAtY[yi] = zi;
        }
        boolean[] pres = new boolean[k];
        long best = 0;
        for (int b = 0; b < k; b++) {
            Arrays.fill(pres, false);
            pres[0] = true;
            pres[k - 1] = true;
            for (int t = b + 1; t < k; t++) {
                // при переходе к верхней границе Y[t] точки с Y-индексом t-1
                // становятся строго между границами
                if (t - 1 > b) {
                    int zi = zAtY[t - 1];
                    if (zi >= 0) pres[zi] = true;
                }
                long maxGap = 0, last = Z[0];
                for (int j = 1; j < k; j++) {
                    if (pres[j]) {
                        long g = Z[j] - last;
                        if (g > maxGap) maxGap = g;
                        last = Z[j];
                    }
                }
                long area = (Y[t] - Y[b]) * maxGap;
                if (area > best) best = area;
            }
        }
        return best;
    }
}
