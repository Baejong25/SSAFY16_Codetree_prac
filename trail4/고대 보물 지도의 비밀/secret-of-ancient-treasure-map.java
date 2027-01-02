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
        memo = new int[N+1][K+1];

        for(int i = 1; i <= N; i++) {
            int used = arr[i-1] < 0 ? 1 : 0;
            for(int c = used; c <= K; c++) {
                memo[i][c] = arr[i-1] + Math.max(0, memo[i-1][c-used]);
                ans = Math.max(ans, memo[i][c]);
            }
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
}