import java.util.*;
public class Main {
    public static int n;
    public static int[] s, e, p, memo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        s = new int[n+1];
        e = new int[n+1];
        p = new int[n+1];
        memo = new int[n+1];
        Arrays.fill(memo, -1);
        for (int i = 1; i <= n; i++) {
            s[i] = sc.nextInt();
            e[i] = sc.nextInt();
            p[i] = sc.nextInt();
        }
        System.out.println(DFS(0));
    }

    public static int DFS(int start) {
        if(memo[start] != -1) return memo[start];

        int best = 0;
        for(int i = 1; i <= n; i++) {
            if(s[i] > e[start]) {
                best = Math.max(best, DFS(i)+p[i]);
            }
        }
        return memo[start] = best;
    }
}