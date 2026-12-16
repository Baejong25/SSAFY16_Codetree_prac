import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static int n, h, m;
    public static int[][] a, shel, hum, spot;
    public static boolean[][] visited;
    public static ArrayDeque<int[]> time;
    public static int[] dx = {0, 0, -1, 1}, dy = {-1, 1, 0, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        h = sc.nextInt();
        m = sc.nextInt();
        a = new int[n][n];
        
        int hi = 0;
        int id = 0;
        shel = new int[m][3];
        hum = new int[h][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
                if(a[i][j] == 3) {
                    shel[hi++] = new int[] {i, j, 0}; 
                }
                if(a[i][j] == 2) {
                    hum[id++] = new int[] {i, j};
                }
            }
        }

        spot = new int[n][n];
        um();

        for(int[] ar : spot) {
            for(int a : ar) {
                System.out.print(a+" ");
            }
            System.out.println();
        }
    }

    public static void um() {
        time = new ArrayDeque<>();
        
        for(int i = 0; i < m; i++) {
            visited = new boolean[n][n];
            time.add(new int[] {shel[i][0], shel[i][1], 0});
            visited[shel[i][0]][shel[i][1]] = true;
        }

        while(!time.isEmpty()) {
            int[] curr = time.poll();

            for(int d = 0; d < 4; d++) {
                int nx = curr[1] + dx[d];
                int ny = curr[0] + dy[d];

                if(nx >= n || ny >= n || nx < 0 || ny < 0) continue;
                if(a[ny][nx] == 1) continue;
                if(a[ny][nx] == 2) {
                    if(spot[ny][nx] == 0) {
                        spot[ny][nx] = curr[2]+1;
                    } else {
                        spot[ny][nx] = spot[ny][nx] > curr[2]+1 ? curr[2]+1 : spot[ny][nx];
                    }
                }
                if(visited[ny][nx]) continue;

                visited[ny][nx] = true;
                time.add(new int[] {ny, nx, curr[2]+1});
            }
        }

        for(int i = 0; i < h; i++) {
            spot[hum[i][0]][hum[i][1]] = spot[hum[i][0]][hum[i][1]] == 0 ? -1 : spot[hum[i][0]][hum[i][1]];
        }
    }
}