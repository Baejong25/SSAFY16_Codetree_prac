import java.util.Scanner;

public class Main {
    public static int n, bom, big, exp, how;
    public static int[][] grid;
    public static boolean[][] pu;
    public static int[] dx = {-1, 0, 1, 0}, dy = {0, -1, 0, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        pu = new boolean[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        bom = 0;
        big = 1;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(!pu[i][j])  {
                    how = 0;
                    puyo(j, i);
                    if(how >= 4) {
                        bom++;
                    }
                    if(big < how) {
                        big = how;
                    }
                }
            }
        }
        System.out.println(bom+" "+big);
    }

    public static void puyo(int x, int y) {
        for(int d = 0; d < 4; d++) {
            int nX = x + dx[d];
            int nY = y + dy[d];

            if(nX >= n || nY >= n || nX < 0 || nY < 0) continue;
            if(grid[y][x] != grid[nY][nX]) continue;
            if(pu[nY][nX]) continue;

            pu[nY][nX] = true;
            how++;
            puyo(nX, nY);
        }
    }
}