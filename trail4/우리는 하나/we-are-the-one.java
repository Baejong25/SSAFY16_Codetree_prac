import java.util.*;
public class Main {
    public static int n, k, u, d, ans;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};
    public static int[][] grid, city;
    public static boolean[][] visited;
    public static ArrayDeque<int[]> move;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        u = sc.nextInt();
        d = sc.nextInt();
        grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        city = new int[k][2];
        ans = 0;
        choose(0, 0);
        System.out.println(ans);
    }

    public static void choose(int idx, int cnt) {
        if(cnt == k) {
            ans = Math.max(ans, BFS());
            return;
        }
        if((n*n) - idx < k - cnt) return;

        int r = idx / n;
        int c = idx % n;

        choose(idx+1, cnt);
        city[cnt] = new int[] {r, c};
        choose(idx+1, cnt+1);
    }

    public static int BFS() {
        move = new ArrayDeque<>();
        visited = new boolean[n][n];
        int cnt = 0;

        for(int i = 0; i < k; i++) {
            move.add(city[i]);
            visited[city[i][0]][city[i][1]] = true;
            cnt++;
        }

        while(!move.isEmpty()) {
            int[] curr = move.poll();

            for(int di = 0; di < 4; di++) {
                int nx = curr[1] + dx[di];
                int ny = curr[0] + dy[di];

                if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
                if(visited[ny][nx]) continue;

                if(Math.abs(grid[ny][nx]-grid[curr[0]][curr[1]]) >= u && Math.abs(grid[ny][nx]-grid[curr[0]][curr[1]]) <= d) {
                    visited[ny][nx] = true;
                    move.add(new int[] {ny, nx});
                    cnt++;
                }
            }
        }
        return cnt;
    }
}