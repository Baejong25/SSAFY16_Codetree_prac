import java.util.*;

public class Main {
    public static int n, k;
    public static int[][] grid, state, rot;
    public static ArrayDeque<int[]> spread;
    public static int[] dx = {0, 0, -1, 1} , dy = {-1, 1, 0, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        grid = new int[n][n];
        rot = new int[k][2];
        int id = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
                if(grid[i][j] == 2) {
                    rot[id++] = new int[] {i, j};
                }
            }
        }
        state = new int[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(state[i], -1);
        }
        BFS();
        show();
    }

    public static void BFS() {
        spread = new ArrayDeque<>();
        for(int i = 0; i < k; i++) {
            spread.add(new int[] {rot[i][0], rot[i][1], 0});
            state[rot[i][0]][rot[i][1]] = 0;
        }

        while(!spread.isEmpty()) {
            int[] curr = spread.poll();

            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= n || ny >= n || ny < 0 || nx < 0) continue;
                if(grid[ny][nx] == 0 || grid[ny][nx] == 2) continue;
                if(state[ny][nx] != -1) continue;

                state[ny][nx] = curr[2]+1;
                spread.add(new int[] {ny, nx, curr[2]+1});
            }
        }
    }

    public static void show() {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && state[i][j] == -1) {
                    state[i][j] = -2;
                }
                System.out.print(state[i][j]+" ");
            }
            System.out.println();
        }
    }
}