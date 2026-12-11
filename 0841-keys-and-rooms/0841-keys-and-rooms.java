class Solution {
    public void bfs(List<List<Integer>> rooms,boolean [] visted,int n  ){
           Queue<Integer> q = new LinkedList<>();
           q.add(0);
           visted[0]= true;
           while(!q.isEmpty()){
              int front = q.poll();
              for(int j =0;j<rooms.get(front).size();j++){
                  int key =  rooms.get(front).get(j);
                  if(visted[key]== false){
                    visted[key]= true;
                    q.add(key);
                  }
                  
              }
              
             
           }  

    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean [] visted = new boolean[n];
        bfs(rooms,visted,n);
        for(int i =0;i<n;i++){
            if(!visted[i]){
                return false;
            }
        }
        return true;
   
    }
}