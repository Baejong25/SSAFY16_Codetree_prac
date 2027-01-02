import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        String[] words = new String[n + 1];
        HashMap<String, Integer> alphs = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            words[i] = br.readLine().trim();
            alphs.put(words[i], i);
        }
        String[] queries = new String[m];
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < m; i++) {
            queries[i] = br.readLine().trim();
            if(Character.isDigit(queries[i].charAt(0))) {
                ans.append(words[Integer.parseInt(queries[i])]).append("\n");
            } else if(i < m-1){
                ans.append(alphs.get(queries[i])).append("\n");
            } else {
                ans.append(alphs.get(queries[i]));
            }
        }
        System.out.println(ans);
    }
}
