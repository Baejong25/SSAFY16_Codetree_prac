import java.util.Scanner;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n, ans;
    static int[] a, b;
    static int[][] score;

    public static void main(String[] args) throws IOException {
        input();
        System.out.println(DP(0,0));
    }

    static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        a = new int[n];
        b = new int[n];
        score = new int[n][n];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            b[i] = Integer.parseInt(st.nextToken());
        }
        for(int[] a : score) {
            Arrays.fill(a, -1);
        }
    }

    static int DP(int ai, int bi) {
        if(ai == n || bi == n) return 0;
        if(score[ai][bi] != -1) return score[ai][bi];

        int best = DP(ai+1, bi+1);
        if(a[ai] > b[bi]) {
            best = Math.max(best, DP(ai, bi+1) + b[bi]);
        } else if(a[ai] < b[bi]) {
            best = Math.max(best, DP(ai+1, bi));
        }
        return score[ai][bi] = best;
    }
}