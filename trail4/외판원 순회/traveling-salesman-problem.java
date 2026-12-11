import java.util.*;

public class Main {
    public static int n, ans;
    public static int[][] cost;
    public static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        cost = new int[n][n];
        visited = new boolean[n];
        ans = 50000 * n;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = sc.nextInt();
            }
        }

        visited[0] = true;
        visiting(0, 0);
        System.out.println(ans);
    }

    public static void visiting(int now, int sum) {
        if(nowhere()) {
            if(cost[now][0] != 0) {
                ans = Math.min(ans, sum+cost[now][0]);
            }
            return;
        }

        for(int go = 0; go < n; go++) {
            if(cost[now][go] == 0) continue;
            if(visited[go]) continue;

            visited[go] = true;
            visiting(go, sum+cost[now][go]);
            visited[go] = false;
        }
    }

    public static boolean nowhere() {
        for(int i = 0; i < n; i++) {
            if(!visited[i]) return false;
        }
        return true;
    }
}