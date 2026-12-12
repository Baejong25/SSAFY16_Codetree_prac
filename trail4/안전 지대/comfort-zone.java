import java.util.Scanner;
public class Main {
    public static int n, m, high, ans, layer;
    public static int[][] grid;
    public static int[] dx = {-1, 0, 1, 0}, dy = {0, -1, 0, 1};
    public static boolean[][] checked;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        high = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
                high = Math.max(high, grid[i][j]);
            }
        }

        ans = 0;
        layer = 1;
        for(int l = 1; l <= high; l++) {
            checked = new boolean[n][m];
            int sur = 0;
            for(int i = 0; i < n; i++) {
                for(int j = 0; j < m; j++) {
                    if(l < grid[i][j] && !checked[i][j]) {
                        sur++;
                        DFS(j, i, l);
                    }
                }
            }
            if(sur > ans) {
                layer = l;
                ans = sur;
            }
        }
        System.out.println(layer+" "+ans);
    }

    public static void DFS(int x, int y, int h) {
        for(int d = 0; d < 4; d++) {
            int nX = x + dx[d];
            int nY = y + dy[d];

            if(nY >= n || nX >= m || nX < 0 || nY < 0) continue;
            if(grid[nY][nX] <= h) continue;
            if(checked[nY][nX]) continue;

            checked[nY][nX] = true;
            DFS(nX, nY, h);
        }
    }
}