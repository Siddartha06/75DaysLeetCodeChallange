class Solution {
    public double maxProbability(int n, int[][] edges, double[] s, int st, int end) {
        ArrayList<ArrayList<double []>> adj = new ArrayList<>();
        for(int i =0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i =0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(new double [] {v,s[i]});
            adj.get(v).add(new double [] {u,s[i]});
        }
        double dis [] = new double [n];
        dis[st]=1.0;
        PriorityQueue<double[]> pq =
            new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
            pq.add(new double [] {st,1.0});

            while(!pq.isEmpty()){
                double  front [] = pq.poll();
                int  v = (int) front[0];
                double prob =  front[1];
                if (prob < dis[v]){
                    continue;
                }
                if(v == end){
                    return prob;
                }
                for(double nei [] : adj.get(v)){
                   int vertex = (int) nei[0];
                   double probability = nei[1];
                   double newProb = probability*prob;
                   if(newProb > dis[vertex]){
                       dis[vertex] = newProb;
                       pq.add(new double[]{vertex, newProb});
                   }

                   

                }

            }
            return 0.0;
    }
}