import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] coin = new int[n];
        for (int i = 0; i < n; i++) {
            coin[i] = sc.nextInt();
        }

        int[] tabu = new int[m+1];
        Arrays.fill(tabu, -1);
        tabu[0] = 0;

        for(int i = 1; i <= m; i++) {
            int cnt = -1;
            for(int c = 0; c < n; c++) {
                if(i < coin[c]) continue;
                if(tabu[i-coin[c]] == -1) continue;
                cnt = Math.max(tabu[i-coin[c]]+1, cnt);
            }
            tabu[i] = cnt;
        }
        System.out.println(tabu[m]);
    }
}