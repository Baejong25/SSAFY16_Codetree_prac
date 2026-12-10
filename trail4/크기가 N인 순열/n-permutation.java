import java.util.Scanner;
public class Main {
    public static int n;
    public static int[] arr;
    public static boolean[] used;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        arr = new int[n];
        used = new boolean[n+1];
        
        DFS(0);
    }

    public static void DFS(int idx) {
        if(idx == n) {
            show();
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(used[i]) continue;

            arr[idx] = i;
            used[i] = true;
            DFS(idx+1);
            used[i] = false;
        }
    }

    public static void show() {
        for(int a : arr) {
            System.out.print(a+" ");
        }
        System.out.println();
    }
}