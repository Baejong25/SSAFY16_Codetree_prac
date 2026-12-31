import java.util.Scanner;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n;
    static int[] stairs;
    static int[][] state;

    public static void main(String[] args) throws IOException {
        input();
        state = new int[4][n+1];
        for(int[] a : state) {
            Arrays.fill(a, -1);
        }
        state[0][0] = 0;

        for(int i = 0; i < 4; i++) {
            int cnt = i;
            for(int j = 1; j <= n; j++) {
                if(j >= 2 && state[i][j-2] != -1) {
                    state[i][j] = Math.max(state[i][j], state[i][j-2]+stairs[j-1]);
                }
                if(i > 0 && state[i-1][j-1] != -1) {
                    state[i][j] = Math.max(state[i][j], state[i-1][j-1]+stairs[j-1]);
                }
            }
        }
        int ans = state[0][n];
        for(int i = 1; i < 4; i++) {
            ans = Math.max(ans, state[i][n]);
        }
        System.out.println(ans);
    }

    static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        stairs= new int[n];
        for(int i = 0; i < n; i++) {
            stairs[i] = Integer.parseInt(st.nextToken());
        }
    }
}