import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n];
        int[] tab = new int[m+1];
        Arrays.fill(tab, -1);

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        tab[0] = 0;
        for(int i = 0; i < n; i++) {
            for(int j = m; j >= 0; j--) {
                if(j-arr[i] < 0) continue;
                if(tab[j-arr[i]] != -1) {
                    if(tab[j] == -1) {
                        tab[j] = tab[j-arr[i]]+1;
                    } else {
                        tab[j] = Math.min(tab[j-arr[i]]+1, tab[j]);
                    }
                }
            }
        }
        System.out.println(tab[m]);
    }
}