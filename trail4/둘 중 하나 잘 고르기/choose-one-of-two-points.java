import java.util.Scanner;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    static BufferedReader rb = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n;
    static int[] blue, red;
    static int[][] cards;

    public static void main(String[] args) throws IOException{
        input();
        DP();
        System.out.println(cards[2*n][n]);
    }

    static void input() throws IOException {
        st = new StringTokenizer(rb.readLine());
        n = Integer.parseInt(st.nextToken());
        
        red = new int[2*n];
        blue = new int[2*n];
        for(int i = 0; i < 2*n; i++) {
            st = new StringTokenizer(rb.readLine());
            red[i] = Integer.parseInt(st.nextToken());
            blue[i] = Integer.parseInt(st.nextToken());
        }
        cards = new int[2*n+1][2*n+1];
    }

    static void DP() {
        for(int[] a : cards) Arrays.fill(a, Integer.MIN_VALUE);
        cards[0][0] = 0;

        for(int i = 0; i < 2*n; i++) {
            for(int j = 0; j <= i; j++) {
                int now = cards[i][j];
                cards[i+1][j] = Math.max(cards[i+1][j], now+blue[i]);
                cards[i+1][j+1] = Math.max(cards[i+1][j+1], now+red[i]);
            }
        }
    }
}