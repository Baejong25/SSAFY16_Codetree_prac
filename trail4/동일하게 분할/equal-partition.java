import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        if(sum % 2 != 0) {
            System.out.println("No");
            return;
        }

        int ans = 0;
        boolean[] check = new boolean[sum+1];
        check[0] = true;
        for(int i = 0; i < n; i++) {
            for(int j = sum; j >= arr[i]; j--) {
                if(check[j-arr[i]]) {
                    check[j] = true;
                    if(j == sum/2) {
                        ans = 1;
                        break;
                    }
                }
            }
            if(ans == 1) {
                break;
            }
        }
        System.out.println(ans == 0 ? "No" : "Yes");
    }
}