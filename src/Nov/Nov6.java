package Nov;

import java.util.*;

//Count Zero Request Servers -> Leetcode 2747
public class Nov6 {

    //Brute force -> O(Q*L)      Getting TLE
//    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
//        int m = queries.length;
//        int[] ans = new int[m];
//        for(int i=0;i<m;i++){
//            int start = queries[i] - x;
//            int end = queries[i]; // range [queries[i] - x, queries[i]]
//            Set<Integer> activeServer = new HashSet<>();
//
//            for(int[] log:logs){
//                int server_id = log[0];
//                int time = log[1];
//
//                if(time >= start && time <= end){
//                    activeServer.add(server_id);
//                }
//            }
//            ans[i] = n - activeServer.size();
//        }
//        return ans;
//    }


    // Sorting + Sliding window
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs,(a,b) -> Integer.compare(a[1],b[1]));

        int q = queries.length;
        int[][] sortedQueries = new int[q][2];
        for(int i=0;i<q;i++){
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries,(a,b) -> Integer.compare(a[0],b[0]));

        int[] freq = new int[n+1];
        int[] ans = new int[q];

        int activeServers = 0;

        int left = 0;
        int right = 0;
        int len = logs.length;

        for(int[] query : sortedQueries){
            int end = query[0];
            int start = end - x;
            int originalIdx = query[1];

            //Adding new logs entering the window
            while(right < len && logs[right][1] <= end){
                int serverId = logs[right][0];

                if(freq[serverId] == 0) activeServers++;

                freq[serverId]++;
                right++;
            }

            //removing expired logs
            while(left < len && logs[left][1] < start){
                int serverId = logs[left][0];

                freq[serverId]--;
                if(freq[serverId] == 0) activeServers--;
                left++;
            }

            ans[originalIdx] = n - activeServers;
        }

        return ans;
    }



    // with map counting freq
//    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
//        int m = queries.length;
//        int[] ans = new int[m];
//
//        int[][] q = new int[m][2];
//
//        for (int i = 0; i < m; i++) {
//            q[i][0] = queries[i];
//            q[i][1] = i;
//        }
//
//        Arrays.sort(logs, (a, b) -> a[1] - b[1]);
//        Arrays.sort(q, (a, b) -> a[0] - b[0]);
//
//        Map<Integer, Integer> map = new HashMap<>();
//
//        int left = 0;
//        int right = 0;
//
//        for (int i = 0; i < m; i++) {
//
//            int time = q[i][0];
//            int index = q[i][1];
//
//            //Adding new logs entering the window
//            while (right < logs.length && logs[right][1] <= time) {
//                int server = logs[right][0];
//                map.put(server, map.getOrDefault(logs[right][0], 0) + 1);
//                right++;
//            }
//
//            //removing expired logs
//            while (left < right && logs[left][1] < time - x) {
//                int server = logs[left][0];
//
//                map.put(server, map.get(server) - 1);
//
//                if (map.get(server) == 0) {
//                    map.remove(server);
//                }
//
//                left++;
//            }
//
//            ans[index] = n - map.size();
//        }
//
//        return ans;
//    }
}
