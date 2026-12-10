import java.util.Scanner;

public class Main {
    public static int n, m;
    public static int[] hand;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        hand = new int[m];
        pick(0, 0);
    }

    public static void pick(int idx, int now) {
        if(idx == m) {
            show();
            return;
        }

        for(int i = now+1; i <= n; i++) {
            hand[idx] = i;
            pick(idx+1, i);
        }
    }

    public static void show() {
        for(int a : hand) {
            System.out.print(a+" ");
        }
        System.out.println();
    }
}