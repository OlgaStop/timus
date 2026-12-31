package timus;
import java.io.*;
import java.util.*;
public class t_1115 { static int n, m;
    static int[] ship;      // длины кораблей (по убыванию)
    static int[] shipOrig;  // исходные индексы кораблей
    static int[] rowCap;    // ёмкости рядов (по убыванию)
    static int[] rowOrig;   // исходные индексы рядов
    static boolean[] used;
    static int[] assign;    // индекс ряда для каждого корабля в порядке ship
    static long nodes;

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        n = fs.nextInt();
        m = fs.nextInt();
        int[] shipsIn = new int[n];
        long total = 0;
        for (int i = 0; i < n; i++) { shipsIn[i] = fs.nextInt(); total += shipsIn[i]; }
        int[] rowsIn = new int[m];
        long rowTotal = 0;
        for (int i = 0; i < m; i++) { rowsIn[i] = fs.nextInt(); rowTotal += rowsIn[i]; }

        if (total != rowTotal) { System.out.println(0); return; }

        int[] result = solve(n, m, shipsIn, rowsIn);
        if (result == null) { System.out.println(0); return; }

        List<List<Integer>> rows = new ArrayList<>();
        for (int r = 0; r < m; r++) rows.add(new ArrayList<Integer>());
        for (int i = 0; i < n; i++) rows.get(result[i]).add(shipsIn[i]);

        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < m; r++) {
            List<Integer> lst = rows.get(r);
            Collections.sort(lst);
            Collections.reverse(lst);
            sb.append(lst.size()).append('\n');
            for (int j = 0; j < lst.size(); j++) {
                if (j > 0) sb.append(' ');
                sb.append(lst.get(j));
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    static int[] solve(int n, int m, int[] shipsIn, int[] rowsIn) {
        t_1115.n = n;
        t_1115.m = m;

        // Сортируем корабли по убыванию
        Integer[] so = new Integer[n];
        for (int i = 0; i < n; i++) so[i] = i;
        Arrays.sort(so, (a, b) -> shipsIn[b] - shipsIn[a]);

        ship = new int[n];
        shipOrig = new int[n];
        for (int i = 0; i < n; i++) {
            ship[i] = shipsIn[so[i]];
            shipOrig[i] = so[i];
        }

        // Сортируем ряды по убыванию
        Integer[] ro = new Integer[m];
        for (int i = 0; i < m; i++) ro[i] = i;
        Arrays.sort(ro, (a, b) -> rowsIn[b] - rowsIn[a]);

        rowCap = new int[m];
        rowOrig = new int[m];
        for (int i = 0; i < m; i++) {
            rowCap[i] = rowsIn[ro[i]];
            rowOrig[i] = ro[i];
        }

        used = new boolean[n];
        assign = new int[n];
        Arrays.fill(assign, -1);
        nodes = 0;

        if (!dfs(0, rowCap[0], 0, 0)) return null;

        int[] res = new int[n];
        for (int i = 0; i < n; i++) res[shipOrig[i]] = rowOrig[assign[i]];
        return res;
    }

    static boolean dfs(int r, int left, int pos, int usedNow) {
        nodes++;
        if (nodes > 5_000_000L) return false; // защита от зависания

        if (left == 0) {
            r++;
            if (r == m) return usedNow == n;
            left = rowCap[r];
            pos = 0;
        }

        int remShips = n - usedNow;
        int remRows = m - r;
        if (remShips < remRows) return false;

        if (remShips == remRows) {
            // каждый оставшийся ряд получает ровно один корабль
            int[] need = new int[remRows];
            int[] needRow = new int[remRows];
            need[0] = left;
            needRow[0] = r;
            for (int k = 1; k < remRows; k++) {
                need[k] = rowCap[r + k];
                needRow[k] = r + k;
            }
            int[] have = new int[remRows];
            int[] haveIdx = new int[remRows];
            int c = 0;
            for (int i = 0; i < n && c < remRows; i++) {
                if (!used[i]) { have[c] = ship[i]; haveIdx[c] = i; c++; }
            }
            if (c != remRows) return false;
            sortPairs(need, needRow);
            sortPairs(have, haveIdx);
            for (int k = 0; k < remRows; k++) {
                if (need[k] != have[k]) return false;
            }
            for (int k = 0; k < remRows; k++) {
                used[haveIdx[k]] = true;
                assign[haveIdx[k]] = needRow[k];
            }
            return true;
        }

        // Проверка: самый большой неиспользованный корабль должен влезть в текущий ряд
        if (pos == 0) {
            int maxU = -1, minU = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!used[i]) {
                    int w = ship[i];
                    if (w > maxU) maxU = w;
                    if (w < minU) minU = w;
                }
            }
            if (maxU > left) return false;
            if (minU > rowCap[m - 1]) return false;
        }

        boolean[] seen = new boolean[101];
        for (int i = pos; i < n; i++) {
            if (used[i]) continue;
            int v = ship[i];
            if (v > left) continue;
            if (seen[v]) continue;
            seen[v] = true;
            used[i] = true;
            assign[i] = r;

            boolean ok;
            if (v == left) {
                if (r + 1 == m) ok = (usedNow + 1 == n);
                else ok = dfs(r + 1, rowCap[r + 1], 0, usedNow + 1);
                if (ok) return true;
            } else if (dfs(r, left - v, i + 1, usedNow + 1)) {
                return true;
            }

            used[i] = false;
            assign[i] = -1;
        }
        return false;
    }

    static void sortPairs(int[] val, int[] tag) {
        for (int i = 1; i < val.length; i++) {
            int v = val[i], t = tag[i], j = i - 1;
            while (j >= 0 && val[j] > v) {
                val[j + 1] = val[j];
                tag[j + 1] = tag[j];
                j--;
            }
            val[j + 1] = v;
            tag[j + 1] = t;
        }
    }

    static class FastScanner {
        private final InputStream is;
        private final byte[] buf = new byte[1 << 16];
        private int pos = 0, len = 0;

        FastScanner(InputStream is) {
            this.is = is;
        }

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
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }
            int v = 0;
            while (c > ' ') {
                v = v * 10 + (c - '0');
                c = read();
            }
            return v * sign;
        }
    }
}

