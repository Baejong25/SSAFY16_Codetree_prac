import java.util.*;

public class Main {
    public static int n, ans;
    public static int[] rec;
    public static ArrayDeque<int[]> proc;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        rec = new int[n+3];
        Arrays.fill(rec, n);
        ans = 0;
        DP();
        System.out.println(rec[1]);
    }

    public static void DP() {
        proc = new ArrayDeque<>();

        proc.add(new int[] {n, 0});
        rec[n] = 0;

        while(!proc.isEmpty()) {
            int[] now = proc.poll();

            if(now[0] > n+2 || now[0] < 1) continue;
            if(rec[now[0]] < now[1]) continue;

            rec[now[0]] = now[1];

            proc.add(new int[] {now[0]-1, now[1]+1});
            proc.add(new int[] {now[0]+1, now[1]+1});
            if(now[0]%2 == 0) {
                proc.add(new int[] {now[0]/2, now[1]+1});
            }
            if(now[0]%3 == 0) {
                proc.add(new int[] {now[0]/3, now[1]+1});
            }
        }
    }
}