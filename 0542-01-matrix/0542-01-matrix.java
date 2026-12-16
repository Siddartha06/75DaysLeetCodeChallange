class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n= mat.length;
        int m= mat[0].length;

        Queue<int[]> q= new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                }
            }
        }
        int[][] ans= new int[n][m];

        while(!q.isEmpty()){
            int[] curr= q.poll();
            int row= curr[0];
            int col= curr[1];

            if (col - 1 >= 0 && mat[row][col - 1] == 1 && ans[row][col - 1] == 0) {
                ans[row][col - 1] = ans[row][col] + 1;
                q.add(new int[]{row, col - 1});
            }

            if (col + 1 < m && mat[row][col + 1] == 1 && ans[row][col + 1] == 0) {
                ans[row][col + 1] = ans[row][col] + 1;
                q.add(new int[]{row, col + 1});
            }

            if (row - 1 >= 0 && mat[row - 1][col] == 1 && ans[row - 1][col] == 0) {
                ans[row-1][col] = ans[row][col] + 1;
                q.add(new int[]{row - 1, col});
            }

            if (row + 1 < n && mat[row + 1][col] == 1 && ans[row + 1][col] == 0) {
                ans[row + 1][col] = ans[row][col] + 1;
                q.add(new int[]{row + 1, col});
            }
        }
        return ans;
    }
}