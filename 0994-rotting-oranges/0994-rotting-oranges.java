class Triple {
    int row;
    int col;
    int time;
    Triple(int row , int col, int time ){
        this.row = row;
        this.col = col;
        this.time = time;
        
    }
}
class Solution {
    public int orangesRotting(int[][] mat) {
         Queue <Triple> q = new LinkedList<>();
        int n = mat.length;
        int m = mat[0].length;
        for(int i= 0;i<n;i++){
            for(int j= 0;j<m;j++){
                if(mat[i][j] == 2){
                    q.add(new Triple(i,j,0));
                    
                }
            }
        }
        int max = 0;
        
        while(!q.isEmpty()){
            Triple front = q.poll();
            int row = front.row;
            int col = front.col;
            int time = front.time;
            
            if(col-1>=0 && mat[row][col-1]== 1){
                q.add(new Triple(row,col-1,time+1));
                mat[row][col-1]= 2;
            }
            if(col+1< m && mat[row][col+1]== 1){
                q.add(new Triple (row,col+1,time+1));
                mat[row][col+1]= 2;
            }
            if(row-1>=0 && mat[row-1][col]== 1){
                q.add(new Triple(row-1,col,time+1));
                mat[row-1][col]= 2;
            }
            if(row+1<n && mat[row+1][col]== 1){
                q.add(new Triple(row+1,col,time+1));
                mat[row+1][col]= 2;
            }
            
            max = Math.max(time,max);
            
            }
            
            for(int i =0;i<n;i++){
                for(int j = 0;j<m;j++){
                    if(mat[i][j] == 1){
                        return -1;
                    }
                }
            }
            return max;
    }
}