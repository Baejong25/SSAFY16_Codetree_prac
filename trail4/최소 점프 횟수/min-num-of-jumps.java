import java.util.Scanner;
public class Main {
    public static int n, ans;
    public static int[] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        ans = 11;
        hop(0, 0);
        if(ans == 11) {
            ans = -1;
        }
        System.out.println(ans);
    }

    public static void hop(int idx, int cnt) {
        if(cnt > ans) return;
        if(idx >= n-1) {
            ans = cnt;
            return;
        }

        for(int now = 1; now <= arr[idx]; now++) {
            hop(idx+now, cnt+1);
        }
    }
}