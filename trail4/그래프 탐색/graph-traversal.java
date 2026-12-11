import java.util.*;
public class Main {
    public static int n, m;
    public static int[][] adj;
    public static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        adj = new int[n+1][n+1];
        visited = new boolean[n+1];
        
        for (int i = 0; i < m; i++) {
            int st = sc.nextInt();
            int end = sc.nextInt();
            adj[st][end] = 1;
            adj[end][st] = 1;
        }

        DFS(1);

        int ans = 0;
        
        for(boolean a : visited) {
            if(a) ans++;
        }
        if(ans == 0) {
            System.out.println(ans);
        } else {
            System.out.println(--ans);
        }
    }

    public static void DFS(int row) {
        if(nomore(row)) {
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(visited[i]) continue;
            if(adj[row][i] == 1) {
                visited[i] = true;
                DFS(i);
            }
        }
    }

    public static boolean nomore(int row) {
        for(int i = 0; i <= n; i++) {
            if(adj[row][i] == 1 && !visited[i]) return false;
        }
        return true;
    }
}