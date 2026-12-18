import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] reg = new int[n];
        
        if(n >= 2) {
            reg[0] = 1;
            reg[1] = 2;
            for(int i = 2; i < n; i++) {
                reg[i] = (reg[i-1] + reg[i-2]) % 10007;
            }
        } else {
            reg[0] = 1;
        }
        System.out.println(reg[n-1]);
    }
}