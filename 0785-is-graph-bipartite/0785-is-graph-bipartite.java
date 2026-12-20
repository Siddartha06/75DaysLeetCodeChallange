class Solution {
    public boolean isBipartite(int[][] graph) {
        
    
       int n = graph.length;
        int[] vis = new int[n];

        for(int i = 0; i < n; i++) {

            if(vis[i] == 0) {

                Queue<Integer> q = new LinkedList<>();

                q.add(i);
                vis[i] = 1;

                while(!q.isEmpty()) {

                    int node = q.poll();

                   for(int j =0;j < graph[node].length;j++){
                       int value = graph[node][j];
                        if(vis[value] == 0) {

                            if(vis[node] == 1) {
                                vis[value] = 2;
                            }
                            else {
                                vis[value] = 1;
                            }

                            q.add(value);
                        }

                        else if(vis[node] == vis[value]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}