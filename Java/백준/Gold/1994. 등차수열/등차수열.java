import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Map<Integer, Integer>[] dp = new HashMap[n];

        for(int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
        }
        
        // 음이 아닌 정수 n개 -> 등차수열? -> d > 0
        // 무작위 수가 들어온 경우에 오름차순으로 정렬해두기
        Arrays.sort(arr);

        int max_count = 1;
        
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++){

                int d = arr[j] - arr[i];
                int count = dp[i].getOrDefault(d, 1) + 1;

                dp[j].put(d, Math.max(dp[j].getOrDefault(d, 1), count));

                max_count = Math.max(max_count, count);
            }
        }

        System.out.println(max_count);
    }
}