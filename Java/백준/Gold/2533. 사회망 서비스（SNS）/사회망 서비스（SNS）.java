import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // 얼리 아답터가 아닌 사람들은 자신의 모든 친구들이 얼리 아답터일 때만 아이디어를 수용
        // 사이클은 존재 x, 모든 정점은 연결.
        // 친구 관계 트리가 제공됨.

        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        List<Integer>[] graph = new List[n + 1];
        for(int i = 1; i <= n; i++){
            graph[i] = new ArrayList<>();
        }

        int[] count = new int[n + 1];

        for(int i = 1; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph[u].add(v);
            graph[v].add(u);

            count[u]++;
            count[v]++;
        }

        Set<Integer> clear = new HashSet<>();

        Queue<Integer> queue = new ArrayDeque<>();

        for(int i = 1; i <= n; i++){
            if(count[i] == 1){
                queue.offer(i);
            }
        }

        int early_adaptor = 0;
        
        while(!queue.isEmpty()) {
            
            int a = queue.poll();

            if(count[a] <= 0 || clear.contains(a)){
                continue;
            }
            
            count[a]--;
            clear.add(a);

            for(int i = 0; i < graph[a].size(); i++){
                int b = graph[a].get(i);
                
                if(count[b] <= 0 || clear.contains(b)){
                    continue;
                } else{
                    count[b]--;
                    clear.add(b);
                    early_adaptor++;
                    
                    for(int j = 0; j < graph[b].size(); j++){
                        int c = graph[b].get(j);
                        count[c]--;

                        if(count[c] == 1) {
                            queue.offer(c);
                        }
                    }
                }
            }

            
        }

        System.out.println(early_adaptor);
    }
}