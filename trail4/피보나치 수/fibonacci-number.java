import java.util.Scanner;
public class Main {
    public static int n;
    public static int[] fib;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        fib = new int[n+1];

        System.out.println(fibo(n));
    }

    public static int fibo(int n) {
        if(n <= 2) return 1;
        if(fib[n] != 0) return fib[n];

        fib[n] = fibo(n-1) + fibo(n-2);
        return fib[n];
    }
}