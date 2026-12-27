import java.util.*; import java.io.*;

import java.util.*;
/*
	1과 2의 최소 거리의 합

	빈칸: 0 / 집: 1 / 치킨집: 2

    1. 치킨집 위치 저장하기
    2. 집 위치 저장하기
	3. 각 위치의 차들을 쭉 구하기, 그중에서 최소값을 SUM에 더하기
    4. sum 출력
*/
class Solution {
    static List<int[]> chicken;
    static List<int[]> house;
    static List<int[]> chickenSelect;
    static int[][] city;
    static int n, m, answer, minSum;
    public int solution(int n, int m, int[][] city) {
        this.n = n;
        this.m = m;
        this.city = city;

		chicken = new ArrayList<>();
        house = new ArrayList<>();
        chickenSelect = new ArrayList<>();

        answer = Integer.MAX_VALUE;
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(city[i][j] == 1) house.add(new int[]{i, j});
                if(city[i][j] == 2) chicken.add(new int[]{i, j});
            }
        }

        dfs(0, 0);
        
        return answer;
    }

	private static void dfs(int start, int depth) {
        if(depth == m) {
			int total = 0;
            for(int i=0; i<house.size(); i++) {
                minSum = Integer.MAX_VALUE;
                for(int j=0; j<chickenSelect.size(); j++) {
                    int[] houseIndex = house.get(i);
                    int houseX = houseIndex[0];
                    int houseY = houseIndex[1];
                    
                    int[] chickenIndex = chickenSelect.get(j);
                    int chickenX = chickenIndex[0];
                    int chickenY = chickenIndex[1];
    
                    int sum = diff(chickenX, chickenY, houseX, houseY);
                    
                    minSum = Math.min(sum, minSum);
                }
                total += minSum;
        	}
            answer = Math.min(answer, total);
            return;
        }
        
        for(int i=start; i<chicken.size(); i++) {
        	int[] chickenIdx = chicken.get(i);
            int x = chickenIdx[0];
            int y = chickenIdx[1];
            chickenSelect.add(new int[]{x, y});
        	dfs(i+1, depth+1);
            chickenSelect.remove(chickenSelect.size()-1);
        }
    }
    
    private static int diff(int x1, int y1, int x2, int y2) {
        return Math.abs(x1-x2) + Math.abs(y1-y2);
    }
}


// ---- 입출력 코드 ----
public class Main {
    static byte[] __cib_d;
    static int __cib_p, __cib_n;
    static RuntimeException __cib_fail() { return new RuntimeException("__cib_input"); }
    static boolean __cib_ws(byte c) { return c == ' ' || c == '\n' || c == '\r' || c == '\t'; }
    static boolean __cib_more() {
        while (__cib_p < __cib_n && __cib_ws(__cib_d[__cib_p])) __cib_p++;
        return __cib_p < __cib_n;
    }
    static String __cib_tok() {
        if (!__cib_more()) throw __cib_fail();
        int s = __cib_p;
        while (__cib_p < __cib_n && !__cib_ws(__cib_d[__cib_p])) __cib_p++;
        return new String(__cib_d, s, __cib_p - s, java.nio.charset.StandardCharsets.UTF_8);
    }
    static long __cib_ll() {
        if (!__cib_more()) throw __cib_fail();
        boolean neg = false;
        if (__cib_d[__cib_p] == '-' || __cib_d[__cib_p] == '+') neg = __cib_d[__cib_p++] == '-';
        if (__cib_p >= __cib_n || __cib_ws(__cib_d[__cib_p])) throw __cib_fail();
        long v = 0;
        while (__cib_p < __cib_n && !__cib_ws(__cib_d[__cib_p])) {
            int c = __cib_d[__cib_p++] - '0';
            if (c < 0 || c > 9) throw __cib_fail();
            v = v * 10 - c;
        }
        return neg ? v : -v;
    }
    static int __cib_int() { return (int) __cib_ll(); }
    static double __cib_dbl() { return Double.parseDouble(__cib_tok()); }
    static void __cib_nl() {
        if (__cib_p > 0 && __cib_d[__cib_p - 1] != '\n') {
            while (__cib_p < __cib_n && __cib_d[__cib_p] != '\n') __cib_p++;
            if (__cib_p < __cib_n) __cib_p++;
        }
        for (;;) {
            int q = __cib_p;
            while (q < __cib_n && __cib_d[q] != '\n' && __cib_ws(__cib_d[q])) q++;
            if (q < __cib_n && __cib_d[q] == '\n') __cib_p = q + 1;
            else break;
        }
    }
    static String __cib_line() {
        if (__cib_p >= __cib_n) throw __cib_fail();
        int e = __cib_p;
        while (e < __cib_n && __cib_d[e] != '\n') e++;
        String s = new String(__cib_d, __cib_p, e - __cib_p, java.nio.charset.StandardCharsets.UTF_8);
        __cib_p = e;
        return s.trim();
    }
    static String[] __cib_rest() {
        String s = __cib_line();
        return s.isEmpty() ? new String[0] : s.split("\\s+");
    }
    static boolean __cib_has() {
        int q = __cib_p;
        while (q < __cib_n && __cib_ws(__cib_d[q])) q++;
        return q < __cib_n;
    }

    public static void main(String[] __cib_a) throws Exception {
        java.io.InputStream __cib_in = System.in;
        java.io.ByteArrayOutputStream __cib_b = new java.io.ByteArrayOutputStream();
        byte[] __cib_buf = new byte[1 << 16];
        int __cib_k0;
        while ((__cib_k0 = __cib_in.read(__cib_buf)) > 0) __cib_b.write(__cib_buf, 0, __cib_k0);
        __cib_d = __cib_b.toByteArray();
        __cib_n = __cib_d.length;
        StringBuilder __cib_o = new StringBuilder();
        int __cib_cases = 0;
        {
            int __cib_v0 = 0;
            int __cib_v1 = 0;
            int[][] __cib_v2 = null;
            try {
                __cib_v0 = __cib_int();
                __cib_v1 = __cib_int();
                __cib_v2 = new int[(int) (__cib_v0)][(int) (__cib_v0)]; for (int[] __cib_r : __cib_v2) for (int __cib_j = 0; __cib_j < __cib_r.length; __cib_j++) __cib_r[__cib_j] = __cib_int();
            } catch (RuntimeException __cib_e) {
                throw __cib_fail();
            }
            int __cib_r = new Solution().solution(__cib_v0, __cib_v1, __cib_v2);
            if (__cib_cases++ > 0) __cib_o.append('\n');
            __cib_o.append(__cib_r);
        }
        if (__cib_cases > 0) __cib_o.append('\n');
        System.out.print(__cib_o);
        System.out.flush();
    }
}
