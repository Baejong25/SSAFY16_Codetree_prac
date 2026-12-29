import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        int[] memo = new int[sum+1];
        memo[0] = 1;

        for(int i = 0; i < n; i++) {
            for(int j = sum; j >= arr[i]; j--) {
                if(memo[j-arr[i]] == 1) memo[j] = 1;
            }
        }

        int ans = Integer.MAX_VALUE;
        for(int s = 1; s < sum; s++) {
            if(memo[s] > 0) ans = Math.min(ans, Math.abs(sum- 2 * s));
        }
        System.out.println(ans);
    }
}