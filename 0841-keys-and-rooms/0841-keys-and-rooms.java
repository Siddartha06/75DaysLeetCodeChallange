class Solution {
    public void bfs (List<List<Integer>> rooms, int n,boolean visted[]){
     Queue<Integer> q = new LinkedList<>();
     q.add(0);
     visted[0] = true;
     while(!q.isEmpty()){
        int front = q.poll();
        for(int j = 0;j<rooms.get(front).size();j++){
              int ans = rooms.get(front).get(j);
              if(visted[ans] == false ){
                visted[ans] = true;
                q.add(ans);
              }
        }
     }

    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean [] visted  = new boolean [n];
       bfs(rooms,n,visted);
        for(int i=0;i<n;i++){
            if(visted[i]== false ){
                return false;
            }
        }
        return true;

    }
}