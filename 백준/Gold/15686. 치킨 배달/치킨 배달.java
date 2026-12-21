import java.util.*; import java.io.*;

import java.util.*;
import java.io.*;
/*
	모든 집의 가장 가까운 치킨집 사이의 거리의 합

	빈칸: 0 / 집: 1 / 치킨집: 2

	알고리즘: 백트래킹, 맨헤튼 거리

    1. 치킨집 목록 만들기: [A, B, C]
    2. m개 고르는 모든 경우 만들기 → (A,B), (A,C), (B,C) ← 이걸 만드는 게 재귀(comb) 함수
    3. 각 경우마다:
         합 = 0
         모든 집에 대해:
             고른 치킨집들 중 가장 가까운 거리를 구해서
             합에 더하기
    4. 3에서 나온 합들 중 최솟값이 답
*/
class Solution {
    static List<int[]> homeList;
    static List<int[]> chickenList;
    static int[] pick;
    static int n, m;
    static int minSum;
    
    public int solution(int n, int m, int[][] city) {
		this.n = n;
        this.m = m;

		minSum = Integer.MAX_VALUE;
        
        homeList = new ArrayList<>();
        chickenList = new ArrayList<>();
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(city[i][j] == 1) {
                    homeList.add(new int[]{i, j});
                }
                else if(city[i][j] == 2) {
                    chickenList.add(new int[]{i, j});
                }
            }
        }

        pick = new int[m];
        dfs(0, 0);

        return minSum;
    }

	private static void dfs(int start, int depth) {
    	if(depth == m) {
            int sum = 0;
            
            for(int i=0; i<homeList.size(); i++) {
                int[] home = homeList.get(i);
                int min = Integer.MAX_VALUE;
                for(int j=0; j<m; j++) {
                    int[] chicken = chickenList.get(pick[j]);

                    int distance = Math.abs(home[0] - chicken[0]) + Math.abs(home[1] - chicken[1]);
                    min = Math.min(min, distance);
                }
                sum += min;
            }
            minSum = Math.min(minSum, sum);
            return;
        }

 		for(int i=start; i<chickenList.size(); i++) {
           	pick[depth] = i;
            dfs(i+1, depth+1);
        }       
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
