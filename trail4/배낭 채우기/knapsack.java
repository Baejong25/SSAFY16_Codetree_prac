import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] w = new int[n];
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            w[i] = sc.nextInt();
            v[i] = sc.nextInt();
        }

        int[] gram = new int[m+1];
        Arrays.fill(gram, -1);
        gram[0] = 0;

        for(int i = 0; i < n; i++) {
            for(int j = m; j >= 0; j--) {
                if(j < w[i]) continue;
                if(gram[j-w[i]] == -1) continue;
                gram[j] = Math.max(gram[j], gram[j-w[i]]+v[i]);
            }
        }

        int ans = 0;
        for(int best : gram) {
            ans = Math.max(best, ans);
        }
        System.out.println(ans);
    }
}