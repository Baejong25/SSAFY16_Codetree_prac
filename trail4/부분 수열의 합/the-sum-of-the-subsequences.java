import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] memo = new int[m+1];
        Arrays.fill(memo, -1);
        memo[0] = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] > m) continue;
            for(int j = m; j >= 0; j--) {
                if(j < arr[i]) continue;
                if(memo[j-arr[i]] == -1) continue;
                memo[j] = memo[j-arr[i]]+1;
            }
        }
        System.out.println(memo[m] == -1 ? "No" : "Yes");
    }
}