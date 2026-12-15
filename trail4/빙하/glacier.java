import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static int n, m, ans, ans1;
    public static int[][] grid;
    public static boolean[][] liq;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};
    public static ArrayDeque<int[]> outside;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        
        ans = 0;
        ans1 = 0;
        melting(0, 0);
        System.out.println(ans+" "+ans1);
    }

    public static int checking() {
        int ice = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1) ice++;
            }
        }

        liq = new boolean[n][m];
        outside = new ArrayDeque<>();
        outside.add(new int[] {0, 0});

        while(!outside.isEmpty()) {
            int[] curr = outside.poll();
            liq[curr[0]][curr[1]] = true;

            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= m || ny >= n || ny < 0 || nx < 0) continue;
                if(liq[ny][nx] == true) continue;

                liq[ny][nx] = true;
                if(grid[ny][nx] == 0) {
                    outside.add(new int[] {ny, nx});
                } else if(grid[ny][nx] == 1) {
                    grid[ny][nx] = 0;
                }
            }
        }
        return ice;
    }

    public static void melting(int sec, int prev) {
        if(gone()) {
            ans = sec;
            ans1 = prev;
            return;
        }
        melting(sec+1, checking());
    }

    public static boolean gone() {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1) return false;
            }
        }
        return true;
    }
}