class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
class Solution {
    int count=0;
    public void bfs(int [][] grid, int i, int j ){
         Queue<Pair> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
         q.add(new Pair(i,j));
         while(!q.isEmpty()){       
            Pair front = q.poll();
            int row = front.row;
            int col = front.col;
            if (row - 1 >= 0 && grid[row - 1][col] != 1) {
                count++;
            }
            if (row + 1 < n && grid[row + 1][col] != 1) {
                count++;
            }
            if (col - 1 >= 0 && grid[row][col - 1] != 1) {
                count++;
            }
            if (col + 1 < m && grid[row][col + 1] != 1) {
                count++;
            }
           
            if(col == 0){
                count++;
            }
            if(row == 0){
                count++;
            }
            if(row == n-1){
                count++;
            }
            if(col == m-1){
                count++;
            }

         }
    }
    public int islandPerimeter(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        count= 0;
        for(int i =0;i<n;i++){
            for(int j =0;j<m;j++){
                if(grid[i][j] == 1){
                    bfs(grid,i,j);
                }
            }
        }
        return count;
       

    }
}




        