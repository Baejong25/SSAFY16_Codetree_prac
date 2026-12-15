import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static int[] posX = {-1, 1, 2, 2, 1, -1, -2, -2};
    public static int[] posY = {-2, -2, -1, 1, 2, 2, 1, -1};
    public static int n, r1, c1, r2, c2;
    public static ArrayDeque<int[]> pos;
    public static int[][] board;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        r1 = sc.nextInt()-1;
        c1 = sc.nextInt()-1;
        r2 = sc.nextInt()-1;
        c2 = sc.nextInt()-1;
        board = new int[n][n];
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = (n*n);
            }
        }

        chessing();

        if(r2 == r1 && c2 == c1) {
            System.out.println(0);
        } else if(board[r2][c2] == (n*n)) {
            System.out.println(-1);
        } else {
            System.out.println(board[r2][c2]);
        }
    }

    public static void chessing() {
        pos = new ArrayDeque<>();

        board[r1][c1] = 0;
        pos.add(new int[] {r1, c1, 0});

        while(!pos.isEmpty()) {
            int[] curr = pos.poll();

            for(int p = 0; p < 8; p++) {
                int nx = curr[1] + posX[p];
                int ny = curr[0] + posY[p];

                if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
                if(board[ny][nx] <= curr[2]+1) continue;

                board[ny][nx] = curr[2]+1;
                pos.add(new int[] {ny, nx, curr[2]+1});
            }
        }
    }
}