import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] sub = new int[n+1];
        
        sub[0] = 1;
        sub[1] = 1;
        if(n < 2) {
            System.out.println(sub[n]);
            return;
        } else {
            sub[2] = 3;
            for(int i = 2; i <= n; i++) {
                sub[i] = (sub[i-1] + 2 * sub[i-2]) % 10007;
            }
        }
        System.out.println(sub[n]);
    }
}