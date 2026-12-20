import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] lis = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        lis[0] = 1;
        for(int i = 1; i < n; i++) {
            lis[i] = 1;
            for(int j = 0; j < i; j++) {
                if(arr[j] < arr[i]) lis[i] = Math.max(lis[j]+1, lis[i]);
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++) {
            ans = Math.max(lis[i], ans);
        }
        System.out.println(ans);
    }
}