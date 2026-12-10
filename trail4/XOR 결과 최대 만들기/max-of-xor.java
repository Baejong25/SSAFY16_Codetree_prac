import java.util.Scanner;

public class Main {
    public static int n, m, ans;
    public static int[] A, hand;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        A = new int[n];
        hand = new int[m];
        ans = 0;

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }
        making(0, -1);
        System.out.println(ans);
    }

    public static void making(int cho, int now) {
        if(cho >= m) {
            ans = Math.max(ans, show());
            return;
        }

        for(int i = now+1; i < n; i++) {
            hand[cho] = A[i];
            making(cho+1, i);
        }
    }

    public static int show() {
        int result = hand[0];
        for(int i = 1; i < m; i++) {
            result ^= hand[i];
        }
        return result;
    }
}