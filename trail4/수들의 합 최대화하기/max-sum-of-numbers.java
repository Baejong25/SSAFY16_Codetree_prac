import java.util.Scanner;
public class Main {
    public static int n, ans;
    public static int[] pick;
    public static int[][] grid;
    public static boolean[][] possi;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];
        possi = new boolean[n][n];
        pick = new int[n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        ans = 0;
        DFS(0);
        System.out.println(ans);
    }

    public static void DFS(int row) {
        if(row == n) {
            ans = Math.max(ans, additup());
            return;
        }

        for(int i = 0; i < n; i++) {
            if(possi[row][i]) continue;
            erase(i);
            pick[row] = grid[row][i];
            DFS(row+1);
            initialize(i);
        }
    }

    public static int additup() {
        int result = 0;
        for(int a : pick) {
            result += a;
        }
        return result;
    }

    public static void erase(int col) {
        for(int i = 0; i < n; i++) {
            possi[i][col] = true;
        }
    }

    public static void initialize(int col) {
        for(int i = 0; i < n; i++) {
            possi[i][col] = false;
        }
    }
}