class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

    for(int i = 0; i <= n; i++){
    adj.add(new ArrayList<>());
    }
        
        for(int i =0;i<times.length;i++){
            int u = times[i][0];
            int v = times[i][1];
            int weight = times[i][2];
            adj.get(u).add(new int[] {v,weight});

        }
        int count =0;
        int m = adj.size();
        ArrayList<Integer> li = new ArrayList<>();
        int[] distance = new int[m+1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
        (a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[] {k, 0});

            while (!pq.isEmpty()) {
                int[] front = pq.poll();
                int v = front[0];
                int w = front[1];
                if (w > distance[v]) {
                        continue;
                }
                for (int [] neighbour : adj.get(v)) {
                    int vertex = neighbour[0];
                    int weight = neighbour[1];
                    int newWeight = w + weight;
                    if (newWeight < distance[vertex]) {  
                        distance[vertex] = newWeight;
                        pq.add(new int[] {vertex, newWeight});
                     }
                 
                }  
            }
            int max = 0;
            for(int i = 1; i <= n; i++){

            if(distance[i] == Integer.MAX_VALUE){
                return -1;
            }

            max = Math.max(max, distance[i]);
        }

        return max;
    }
}