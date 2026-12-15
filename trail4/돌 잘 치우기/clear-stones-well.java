import java.util.*;

public class Main {
    public static int n, k, m, ans;
    public static int[][] grid, startPoints;
    public static boolean[][] visited;
    public static ArrayList<int[]> rocks;
    public static ArrayDeque<int[]> range;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][n];
        rocks = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
                if(grid[i][j] == 1) {
                    rocks.add(new int[] {i, j});
                }
            }
        }
        startPoints = new int[k][2];
        for (int i = 0; i < k; i++) {
            startPoints[i][0] = sc.nextInt()-1;
            startPoints[i][1] = sc.nextInt()-1;
        }
        ans = 0;
        choose(0, 0);
        System.out.println(ans);
    }

    public static void choose(int idx, int cnt) {
        if(cnt == m) {
            ans = Math.max(ans, walk());
            return;
        }
        if(rocks.size()-idx < m - cnt) return;

        grid[rocks.get(idx)[0]][rocks.get(idx)[1]] = 0;
        choose(idx+1, cnt+1);
        grid[rocks.get(idx)[0]][rocks.get(idx)[1]] = 1;
        choose(idx+1, cnt);
    }

    public static int walk() {
        visited = new boolean[n][n];
        range = new ArrayDeque<>();
        int cnt = 0;

        for(int i = 0; i < k; i++) {
            if(visited[startPoints[i][0]][startPoints[i][1]]) continue;
            range.add(startPoints[i]);
            visited[startPoints[i][0]][startPoints[i][1]] = true;
            cnt++;
        }

        while(!range.isEmpty()) {
            int[] curr = range.poll();
            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
                if(visited[ny][nx] || grid[ny][nx] == 1) continue;
                visited[ny][nx] = true;
                range.add(new int[] {ny, nx});
                cnt++;
            }
        }
        return cnt++;
    }
}