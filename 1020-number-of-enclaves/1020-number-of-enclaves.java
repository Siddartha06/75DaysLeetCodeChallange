class Pair {
    int row;
    int col;
    Pair(int row , int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    int count =0;
    public void bfs (int [][] grid, int i, int j,boolean visited[][]){
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i,j));
        visited[i][j] = true;
        while(!q.isEmpty()){
        Pair front = q.poll();
        int row = front.row;
        int col = front.col;
        if(row-1>=0 && grid[row-1][col] == 1 && visited[row-1][col] == false){
            q.add(new Pair(row-1,col));
            visited[row-1][col] = true;
        }
        if(row+1<n && grid[row +1][col] == 1 && visited[row+1][col] == false ){
            q.add(new Pair(row+1,col));
            visited[row+1][col] = true;
        }
        if(col-1>=0 && grid[row][col-1] == 1 && visited[row][col-1] == false ){
            q.add(new Pair(row,col-1));
            visited[row][col-1] = true;
        }
        if(col+1<m && grid[row][col+1] == 1  && visited[row][col+1] == false){
            q.add(new Pair(row,col+1));
            visited[row][col+1] = true;
        }

        }


    }
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        count = 0;
        boolean visited [][] = new boolean [n][m];
        for (int i = 0; i < n; i++) {
        if (grid[i][0] == 1 && !visited[i][0]) {
            bfs(grid, i, 0, visited);
        }

        if (grid[i][m - 1] == 1 && !visited[i][m - 1]) {
            bfs(grid, i, m - 1, visited);
        }
      }

    for (int j = 0; j < m; j++) {
        if (grid[0][j] == 1 && !visited[0][j]) {
            bfs(grid, 0, j, visited);
        }

        if (grid[n - 1][j] == 1 && !visited[n - 1][j]) {
            bfs(grid, n - 1, j, visited);
        }
    }

     for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            if (grid[i][j] == 1 && !visited[i][j]) {
                count++;
            }
        }
    }

        return count;
    }
}