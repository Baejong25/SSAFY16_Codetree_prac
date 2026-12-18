import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] grid = new long[n+1];

        grid[0] = 1;
        grid[1] = 2;
        for(int i = 2; i <= n; i++) {
            long v = 2 * grid[i-1] + 3 * grid[i-2];

            for(int j = 0; j <= i - 3; j++) {
                v = (v + 2 * grid[j]) % 1_000_000_007L;
            }

            grid[i] = v % 1_000_000_007L;
        }
        System.out.println(grid[n]);
    }
}