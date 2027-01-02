import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] command = new String[n];
        int[] k = new int[n];
        int[] v = new int[n];
        HashMap<Integer, Integer> basic = new HashMap<>();
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            command[i] = st.nextToken();
            k[i] = Integer.parseInt(st.nextToken());
            if (command[i].equals("add")) {
                v[i] = Integer.parseInt(st.nextToken());
                basic.put(k[i], v[i]);
            } else if (command[i].equals("find")) {
                if(basic.containsKey(k[i])) {
                    System.out.println(basic.get(k[i]));
                } else {
                    System.out.println("None");
                }
            } else if (command[i].equals("remove")) {
                basic.remove(k[i]);
            }
        }
    }
}