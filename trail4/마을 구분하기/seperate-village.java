import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static int n, town;
    public static int[][] grid;
    public static boolean[][] checked;
    public static ArrayList<Integer> peo;
    public static int[] dx = {-1, 0, 1, 0}, dy = {0, -1, 0, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        checked = new boolean[n][n];
        peo = new ArrayList<>();

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && !checked[i][j]) {
                    town = 1;
                    checked[i][j] = true;
                    DFS(j, i);
                    peo.add(town);
                }
            }
        }

        System.out.println(peo.size());
        Collections.sort(peo);
        for(int i = 0; i < peo.size(); i++) {
            System.out.println(peo.get(i));
        }
    }

    public static void DFS(int x, int y) {
        for(int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
            if(grid[ny][nx] == 0) continue;
            if(checked[ny][nx]) continue;

            checked[ny][nx] = true;
            town++;
            DFS(nx, ny);
        }
    }
}