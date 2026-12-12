import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static int n, m, ans;
    public static int[][] grid;
    public static boolean[][] visited;
    public static int[] dx = {1, 0, -1, 0}, dy = {0, 1, 0, -1};
    public static ArrayDeque<int[]> seq;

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
        BFS();
        System.out.println(ans);
    }

    public static void BFS() {
        seq = new ArrayDeque<>();
        visited[0][0] = true;
        seq.add(new int[] {0, 0});

        while(!seq.isEmpty()) {
            int[] curr = seq.poll();
            if(curr[0] == m-1 && curr[1] == n-1) {
                ans = 1;
                break;
            }

            for(int d = 0; d < 4; d++) {
                int nx = curr[0] + dx[d];
                int ny = curr[1] + dy[d];

                if(nx < 0 || nx >= m || ny < 0 || ny >= n) continue;
                if(grid[ny][nx] == 0) continue;
                if(visited[ny][nx]) continue;

                visited[ny][nx] = true;
                seq.add(new int[] {nx, ny});
            }
        }
    }
}