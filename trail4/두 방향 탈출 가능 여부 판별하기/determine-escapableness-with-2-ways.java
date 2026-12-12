import java.util.Scanner;
public class Main {
    public static int[] dx = {1, 0}, dy = {0, 1};

    public static int n, m, ans;
    public static int[][] grid;
    public static boolean[][] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        visited = new boolean[n][m];
        
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();
        
        ans = 0;
        search(0, 0);
        System.out.println(ans);
    }

    public static void search(int x, int y) {
        if(x == m-1 && y == n-1) {
            ans = 1;
            return;
        }

        for(int d = 0; d < 2; d++) {
            int newX = x + dx[d];
            int newY = y + dy[d];

            if(newX >= m || newY >= n) continue;
            if(grid[newY][newX] == 0) continue;
            if(visited[newY][newX]) continue;

            visited[newY][newX] = true;
            search(newX, newY);
        }
    }
}