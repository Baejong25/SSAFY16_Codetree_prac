import java.util.StringTokenizer;
import java.util.HashMap;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb;
    static int n, m;
    static int[] arr, queries;
    static HashMap<Integer, Integer> record;

    public static void main(String[] args) throws IOException{
        input();
        System.out.println(sb);
    }

    static void input() throws IOException{
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        record = new HashMap<>();
        st = new StringTokenizer(br.readLine());
        arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            record.put(arr[i], record.getOrDefault(arr[i], 0) + 1);
        }

        sb = new StringBuilder();
        st = new StringTokenizer(br.readLine());
        queries = new int[m];
        for(int i = 0; i < m; i++) {
            queries[i] = Integer.parseInt(st.nextToken());
            if(record.containsKey(queries[i])) {
                sb.append(record.get(queries[i])+" ");
            } else {
                sb.append(0+" ");
            }
        }
    }
}