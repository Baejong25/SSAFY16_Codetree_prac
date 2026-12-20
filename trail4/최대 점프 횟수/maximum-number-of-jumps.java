import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] jump = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.fill(jump, -1);

        jump[0] = 0;
        for(int i = 1; i < n; i++) {
            for(int j = 0; j < i; j++) {
                if(arr[j] == 0) continue;
                if(arr[j]+j >= i && jump[j] != -1) jump[i] = Math.max(jump[i], jump[j]+1);
            }
        }
        int ans = 0;
        for(int a : jump) {
            ans = Math.max(ans, a);
        }
        System.out.println(ans);
    }
}