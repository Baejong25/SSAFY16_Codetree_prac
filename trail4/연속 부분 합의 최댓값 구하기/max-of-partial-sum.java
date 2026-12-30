import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int[] tab = new int[n];
        tab[0] = nums[0];

        for(int i = 1; i < n; i++) {
            tab[i] = Math.max(tab[i-1]+nums[i], nums[i]);
        }

        int ans = -1001;
        for(int a : tab) {
            ans = Math.max(ans, a);
        }
        System.out.println(ans);
    }
}