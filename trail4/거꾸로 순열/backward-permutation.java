import java.util.Scanner;
public class Main {
    public static int n;
    public static int[] arr;
    public static boolean[] choose;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        arr = new int[n];
        choose = new boolean[n+1];
        DFS(0);
    }

    public static void DFS(int dep) {
        if(dep == n) {
            show();
            return;
        }

        for(int i = n; i >= 1; i--) {
            if(choose[i]) continue;

            choose[i] = true;
            arr[dep] = i;
            DFS(dep+1);
            choose[i] = false;
        }
    }

    public static void show() {
        for(int a : arr) {
            System.out.print(a+" ");
        }
        System.out.println();
    }
}