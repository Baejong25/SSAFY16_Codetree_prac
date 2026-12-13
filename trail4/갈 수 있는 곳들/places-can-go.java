import java.util.*;
public class Main {
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};
    public static int n, k, ans;
    public static int[][] grid, starts;
    public static boolean[][] checked;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        grid = new int[n][n];
        checked = new boolean[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        starts = new int[k][2];
        for (int i = 0; i < k; i++) {
            starts[i][0] = sc.nextInt()-1;
            starts[i][1] = sc.nextInt()-1;
        }
        ans = 0;
        for(int i = 0; i < k; i++) {
            if(!checked[starts[i][0]][starts[i][1]]) {
                checked[starts[i][0]][starts[i][1]] = true;
                ans++;
                wander(starts[i][1], starts[i][0]);
            }
        }
        System.out.println(ans);
    }

    public static void wander(int x, int y) {
        for(int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
            if(checked[ny][nx]) continue;
            if(grid[ny][nx] == 1) continue;

            checked[ny][nx] = true;
            ans++;
            wander(nx, ny);
        }
    }


}