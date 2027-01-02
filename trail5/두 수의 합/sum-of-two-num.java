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
        int k = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        HashMap<Integer, Integer> nums = new HashMap<>();
        
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            nums.put(arr[i], nums.getOrDefault(arr[i], 0) + 1);
        }
        
        long ans = 0;
        long ans1 = 0;
        for(int a : nums.keySet()) {
            if(nums.containsKey(k-a)) {
                long b = nums.get(a);
                if(k == 2 * a) {
                    ans1 += b * (b-1) / 2;
                } else {
                    ans += b * nums.get(k-a);
                } 
            } 
        }
        System.out.println(ans/2 + ans1);
    }
}