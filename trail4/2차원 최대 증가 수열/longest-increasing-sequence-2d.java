import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][m];
        int[][] foot = new int[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        for(int i = 0; i < n; i++) {
            Arrays.fill(foot[i], -1);
        }
        foot[0][0] = 1;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(foot[i][j] == -1) continue;

                for(int r = i+1; r < n; r++) {
                    for(int c = j+1; c < m; c++) {
                        if(grid[r][c] > grid[i][j]) {
                            foot[r][c] = Math.max(foot[r][c], foot[i][j]+1);
                        }
                    }
                }
            }
        }

        int ans = 0;
        for(int[] a : foot) {
            for(int b : a) {
                ans = Math.max(ans, b);
            }
        }
        System.out.println(ans);
    }
}