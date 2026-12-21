import java.util.*;
public class Main {
    public static int n;
    public static int[] memo;
    public static int[][] segments;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        memo = new int[1001];
        Arrays.fill(memo, -1);
        segments = new int[n][2];
        for (int i = 0; i < n; i++) {
            segments[i][0] = sc.nextInt();
            segments[i][1] = sc.nextInt();
        }
        System.out.println(DFS(0));
    }
    public static int DFS(int idx) {
        if(memo[idx] != -1) return memo[idx];

        int best = 0;
        for(int[] s : segments) {
            if(s[0] > idx) best = Math.max(best, DFS(s[1])+1);
        }
        return memo[idx] = best;
    }
}