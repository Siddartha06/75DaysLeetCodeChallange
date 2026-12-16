class Pair {
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        Queue<Pair> q = new LinkedList<>();
        int m = board[0].length;
        boolean visited [][] = new boolean [n][m];
        for(int i = 0;i<n;i++){
            if(board[i][0]=='O'){
                q.add(new Pair(i,0));
                  visited[i][0] = true;
            }
            if(board[i][m-1]=='O'){
                q.add(new Pair(i,m-1));
                  visited[i][m-1] = true;
            }
        }
         for(int j = 0;j<m;j++){
            if(board[0][j] =='O'){
                q.add(new Pair(0,j));
                  visited[0][j] = true;
            }
            if(board[n-1][j]=='O'){
                q.add(new Pair (n-1,j));
                  visited[n-1][j] = true;
            }
        }
        while(!q.isEmpty()){
        Pair front = q.poll();
        int row = front.row;
        int col = front.col;
        if((row-1>=0 && board[row-1][col] == 'O') &&  !visited[row-1][col] ){
            q.add(new Pair(row-1,col));
            visited[row-1][col] = true;
          
        }
        if((row+1<n && board[row +1][col] == 'O' )&&  !visited[row+1][col]){
            q.add(new Pair(row+1,col));
            visited[row+1][col] = true;
        }
        if((col-1>=0 && board[row][col-1] == 'O')&&  !visited[row][col-1]){
            q.add(new Pair(row,col-1));
            visited[row][col-1] = true;
        }
        if((col+1<m && board[row][col+1] == 'O') &&  !visited[row][col+1]){
            q.add(new Pair(row,col+1));
             visited[row][col+1] = true;
        }

        }

        for(int i = 0;i<n;i++){
            for(int j =0;j<m;j++){
                if(board[i][j]=='O' &&  !visited[i][j]){
                    board[i][j] ='X';
                }
            }
        }




    }
}