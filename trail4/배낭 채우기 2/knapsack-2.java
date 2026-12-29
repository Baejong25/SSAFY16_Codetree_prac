import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] weight = new int[n];
        int[] value = new int[n];
        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();
            value[i] = sc.nextInt();
        }
        int[] cal = new int[m+1];
        cal[0] = 0;

        for(int i = 1; i <= m; i++) {
            for(int j = 0; j < n; j++) {
                if(i < weight[j]) continue;
                cal[i] = Math.max(cal[i], cal[i-weight[j]]+value[j]);
            }
        }
        System.out.println(cal[m]);
    }
}