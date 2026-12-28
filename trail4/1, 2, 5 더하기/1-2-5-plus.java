import java.util.Scanner;
public class Main {
    public static int n;
    public static int[] nums = {1, 2, 5};
    public static int[] ta;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ta = new int[n+1];
        ta[0] = 1;
        ta[1] = 1;

        DP(n);
        System.out.println(ta[n]);
    }

    public static int DP(int acc) {
        if(acc == 0) return 1;
        if(ta[acc] != 0) return ta[acc];

        int best = 0;
        for(int i = 0; i < 3; i++) {
            if(acc < nums[i]) continue;
            best += DP(acc-nums[i]);
        }
        return ta[acc] = best%10007;
    }
}