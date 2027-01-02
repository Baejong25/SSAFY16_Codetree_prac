import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] arr = new String[n];
        HashMap<String, Integer> colors = new HashMap<>();
        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine().trim();
            colors.put(arr[i], colors.getOrDefault(arr[i], 0) + 1);
        }

        int ans = 0;
        for(String c : colors.keySet()) {
            ans = Math.max(ans, colors.get(c));
        }
        System.out.println(ans);
    }
}