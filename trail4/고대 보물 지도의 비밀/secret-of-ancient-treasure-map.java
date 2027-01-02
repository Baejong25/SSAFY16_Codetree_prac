import java.util.Scanner;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, K;
    static int[] arr;
    static int[][] memo;

    public static void main(String[] args) throws IOException {
        input();
        int ans = Integer.MIN_VALUE;
        for(int s = 0; s < N; s++) {
            int cnt = arr[s] < 0 ? 1 : 0;
            if(cnt > K) continue;
            ans = Math.max(ans, DP(s, cnt));
        }
        System.out.println(ans);
    }

    static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        memo = new int[K+1][N+1];
        for(int[] a : memo) Arrays.fill(a, -1);
    }

    static int DP(int idx, int cnt) {
        if(memo[cnt][idx] != -1) return memo[cnt][idx];

        int best = arr[idx];
        if(idx+1 < N) {
            int next = cnt + (arr[idx+1] < 0 ? 1 : 0);
            if(next <= K) {
                best = Math.max(best, arr[idx] + DP(idx+1, next));
            }
        }
        return memo[cnt][idx] = best;
    }
}