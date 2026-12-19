import java.util.Scanner;

public class Main {
    public static int n, ans;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};
    public static int[][] grid, points;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        points = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                ans = Math.max(ans, dp(i, j));
            }
        }
        System.out.println(ans);
    }

    public static int dp(int y, int x) {
        if(points[y][x] != 0) return points[y][x];

        int best = 1; 
        for(int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if(nx >= n || ny >= n || ny < 0 || nx < 0) continue;
            if(grid[ny][nx] <= grid[y][x]) continue;

            best = Math.max(best, dp(ny, nx) + 1);
        }
        return points[y][x] = best;
    }
}