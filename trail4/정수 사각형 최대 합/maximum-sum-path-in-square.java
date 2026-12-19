import java.util.Scanner;

public class Main {
    public static int n;
    public static int[][] board, matrix;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        matrix = new int[n][n];
        board= new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
                if(i == 0 && j == 0) board[i][j] = matrix[i][j];
                else if(i == 0) board[i][j] = board[i][j-1] + matrix[i][j];
                else if(j == 0) board[i][j] = board[i-1][j] + matrix[i][j];
            }
        }

        for(int i = 1; i < n; i++) {
            for(int j = 1; j < n; j++) {
                board[i][j] = Math.max(board[i-1][j]+matrix[i][j], board[i][j-1]+matrix[i][j]);
            }
        }

        System.out.println(board[n-1][n-1]);
    }
}