import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] lds = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        lds[0] = 1;
        for(int i = 1; i < n; i++) {
            lds[i] = 1;
            for(int j = 0; j < i; j++) {
                if(arr[i] < arr[j]) lds[i] = Math.max(lds[j]+1, lds[i]);
            }
        }
        
        int ans = 0;
        for(int i = 0; i < n; i++) {
            ans = Math.max(lds[i], ans);
        }
        System.out.println(ans);
    }
}