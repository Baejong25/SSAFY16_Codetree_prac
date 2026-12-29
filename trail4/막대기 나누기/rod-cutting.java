import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profit = new int[n];
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }
        int[][] memo = new int[n+1][n+1];

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                memo[j][i] = memo[j-1][i];
                if(j <= i) {
                    memo[j][i] = Math.max(memo[j][i], memo[j][i-j] + profit[j-1]);
                }
            }
        }
        System.out.println(memo[n][n]);
    }
}