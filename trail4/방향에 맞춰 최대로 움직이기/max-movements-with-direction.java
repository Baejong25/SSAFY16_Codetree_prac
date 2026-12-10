import java.util.Scanner;
public class Main {
    public static int n, r, c, ans;
    public static int[][] num, moveDir;
    public static int[] dx = {0, 0, 1, 1, 1, 0, -1, -1, -1};
    public static int[] dy = {0, -1, -1, 0, 1, 1, 1, 0, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        n = sc.nextInt();
        num = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                num[i][j] = sc.nextInt();
            }
        }
        
        moveDir = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                moveDir[i][j] = sc.nextInt();
            }
        }
        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;
        ans = 0;
        
        move(c,r,0);
        System.out.println(ans);
    }

    public static void move(int x, int y, int cnt) {
        int head = moveDir[y][x];
        int now = num[y][x];

        for(int l = 0; l < n; l++) {
            int newX = x + dx[head] * l;
            int newY = y + dy[head] * l;
            if(newX < 0 || newY < 0 || newX >= n || newY >= n) continue;

            if(num[newY][newX] > now) {
                move(newX, newY, cnt+1);
            }
        }
        ans = Math.max(ans, cnt);
    }
}