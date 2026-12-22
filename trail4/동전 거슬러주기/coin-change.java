import java.util.*;

public class Main {
    public static int n, m;
    public static int[] coin, tabul;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        coin = new int[n];
        tabul = new int[m+1];
        Arrays.fill(tabul, -1);
        for (int i = 0; i < n; i++) {
            coin[i] = sc.nextInt();
        }
        int result = DP(m);
        System.out.println(result >= 1_000_000 ? -1 : result);
    }

    public static int DP(int idx) {
        if(idx == 0) return 0;
        if(tabul[idx] != -1) {
            return tabul[idx];
        }

        int tok = 1_000_000;
        for(int i = 0; i < n; i++) {
            if(idx-coin[i] < 0) continue;
            tok = Math.min(DP(idx-coin[i]) + 1, tok);
        }
        return tabul[idx] = tok;
    }
}