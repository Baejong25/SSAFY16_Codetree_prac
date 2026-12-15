import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static int n, m, ans;
    public static int[][] a, steps;
    public static boolean[][] visited;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};
    public static ArrayDeque<int[]> route;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        a = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = sc.nextInt();
        
        ans = -1;
        steps = new int[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                steps[i][j] = (n*m)+1;
            }
        }
        BFS();
        if(steps[n-1][m-1] != (n*m)+1) {
            ans = steps[n-1][m-1];
        }
        System.out.println(ans);
    }

    public static void BFS() {
        route = new ArrayDeque<>();
        visited = new boolean[n][m];

        visited[0][0] = true;
        steps[0][0] = 0;
        route.add(new int[] {0, 0, 0});

        while(!route.isEmpty()) {
            int[] curr = route.poll();

            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= m || ny >= n || nx < 0 || ny < 0) continue;
                if(a[ny][nx] == 0) continue;
                if(visited[ny][nx]) continue;
                if(curr[2] >= steps[ny][nx]) continue;

                visited[ny][nx] = true;
                steps[ny][nx] = curr[2]+1;
                route.add(new int[] {ny, nx, curr[2]+1});
            }
        }
    }
}