import java.util.Scanner;

public class Main {
    public static int n, ans;
    public static int[] pick;
    public static boolean[] picked;
    public static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        pick = new int[n];
        picked = new boolean[n];
        ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        DFS(0);
        System.out.println(ans);
    }

    public static void DFS(int dep) {
        if(dep == n) {
            ans = Math.max(ans, lowest());
            return;
        }

        for(int i = 0; i < n; i++) {
            if(picked[i]) continue;

            pick[dep] = grid[dep][i];
            picked[i] = true;
            DFS(dep+1);
            picked[i] = false;
        }
    }

    public static int lowest() {
        int result = 10000;
        for(int i = 0; i < n; i++) {
            if(result > pick[i]) {
                result = pick[i];
            }
        }
        return result;
    }
}