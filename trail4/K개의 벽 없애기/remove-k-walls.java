import java.util.*;

public class Main {
    public static int n, k, r1, c1, r2, c2, ans;
    public static int[][] grid;
    public static boolean[][] checked;
    public static ArrayList<int[]> walls;
    public static ArrayDeque<int[]> route;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        
        walls = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    walls.add(new int[] {i, j});
                }
            }
        }
        r1 = sc.nextInt()-1;
        c1 = sc.nextInt()-1;
        r2 = sc.nextInt()-1;
        c2 = sc.nextInt()-1;
        
        ans = n*n;
        choose(0, 0);
        System.out.println(ans = ans == n*n ? -1 : ans);

    }

    public static void choose(int idx, int cnt) {
        if(cnt == k) {
            BFS();
            return;
        }
        if(walls.size() - idx < k - cnt) return;

        choose(idx+1, cnt);
        grid[walls.get(idx)[0]][walls.get(idx)[1]] = 0;
        choose(idx+1, cnt+1);
        grid[walls.get(idx)[0]][walls.get(idx)[1]] = 1;
    }

    public static void BFS() {
        checked = new boolean[n][n];
        route = new ArrayDeque<>();

        route.add(new int[] {r1, c1, 0});
        checked[r1][c1] = true;

        while(!route.isEmpty()) {
            int[] curr = route.poll();
            if(curr[0] == r2 && curr[1] == c2) {
                ans = Math.min(ans, curr[2]);
            }
            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
                if(grid[ny][nx] == 1) continue;
                if(checked[ny][nx]) continue;

                route.add(new int[] {ny, nx, curr[2]+1});
                checked[ny][nx] = true;
            }
        }
    }
}