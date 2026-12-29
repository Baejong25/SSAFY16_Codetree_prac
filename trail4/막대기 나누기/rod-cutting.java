import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profit = new int[n];
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }

        int[] memo = new int[n+1];
        memo[0] = 0;
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                if(i < j) continue;
                memo[i] = Math.max(memo[i], memo[i-j]+profit[j-1]);
            }
        }
        System.out.println(memo[n]);
    }
}