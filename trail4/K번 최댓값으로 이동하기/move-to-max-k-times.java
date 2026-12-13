import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Arrays;

public class Main {
    public static int n, k, r, c;
    public static int[][] grid;
    public static boolean[][] checked;
    public static ArrayDeque<int[]> goList;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        r = sc.nextInt()-1;
        c = sc.nextInt()-1;
        
        int nr = r;
        int nc = c;

        for(int i = 0; i < k; i++) {
            int[] result = BFS(nr, nc);
            nr = result[0];
            nc = result[1];
        }
        System.out.println((nr+1)+" "+(nc+1));
    }

    public static int[] BFS(int y, int x) {
        goList = new ArrayDeque<>();
        checked = new boolean[n][n];

        goList.add(new int[] {y, x});
        checked[y][x] = true;
        
        int next = 0;
        int newR = y;
        int newC = x;

        while(!goList.isEmpty()) {
            int[] curr = goList.poll();

            for(int d = 0; d < 4; d++) {
                int ny = curr[0] + dy[d];
                int nx = curr[1] + dx[d];

                if(ny >= n || nx >= n || nx < 0 || ny < 0) continue;
                if(grid[ny][nx] >= grid[y][x]) continue;
                if(checked[ny][nx]) continue;
                
                checked[ny][nx] = true;
                if(next <= grid[ny][nx]) {
                    if(next == grid[ny][nx]) {
                        if(newR > ny) {
                            newR = ny;
                            newC = nx;
                        } else if(newR == ny) {
                            if(newC > nx) {
                                newR = ny;
                                newC = nx;
                            }
                        }
                    } else {
                        next = grid[ny][nx];
                        newR = ny;
                        newC = nx;
                    }
                }
                goList.add(new int[] {ny, nx});
            }
        }
        return new int[] {newR, newC};
    }
}