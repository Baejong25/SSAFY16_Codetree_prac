import java.util.*;
public class Main {
    public static int[] memo;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n+1];
        Arrays.fill(memo, -1);
        System.out.println(up(n));
    }

    public static int up(int dest) {
        if(dest == 1 || dest < 0) {
            return 0;
        }
        if(dest == 0) {
            return 1;
        }
        if(memo[dest] != -1) {
            return memo[dest];
        }

        return memo[dest] = (up(dest-2) + up(dest-3)) % 10007;
    }
}