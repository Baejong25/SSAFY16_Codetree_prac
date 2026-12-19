import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        int[][] board = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0 ; j < n; j++) {
                if(i == 0 && j == 0) board[i][j] = matrix[i][j];
                else if(i == 0) board[i][j] = Math.min(board[i][j-1], matrix[i][j]);
                else if(j == 0) board[i][j] = Math.min(board[i-1][j], matrix[i][j]);
                else board[i][j] = Math.min(Math.max(board[i-1][j], board[i][j-1]), matrix[i][j]);
            }
        }

        System.out.println(board[n-1][n-1]);
    }
}