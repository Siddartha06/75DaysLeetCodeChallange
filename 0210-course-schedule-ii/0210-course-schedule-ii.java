class Solution {
    public int[] findOrder(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int [] sant = new int [n];
        for(int j =0;j<n;j++){
            adj.add(new ArrayList<>());
        }
        for(int i =0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(v).add(u);
        }
        
        int m = adj.size();
        int []in = new int[m];
        for(ArrayList<Integer> li: adj){
            for(int v : li)
            in[v]++;
        }
        Queue<Integer> q= new ArrayDeque<>();
        for(int i =0;i<n;i++){
            if(in[i]==0) q.add(i);
        }
        int size = 0;
        while(!q.isEmpty()){
            int front = q.poll();
            sant[size]=front;
            size++;
            for(int v : adj.get(front)){
                if(--in[v]==0) q.add(v);
            }
        }
        if(size!=n){
            return new int[0];
        }
        return sant;
    }
}