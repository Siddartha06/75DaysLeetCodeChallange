import java.util.*;

class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        Queue<Pair> q = new LinkedList<>();

        int n = image.length;
        int m = image[0].length;

        int oc = image[sr][sc];

        if (oc == color) {
            return image;
        }

        q.add(new Pair(sr, sc));
        image[sr][sc] = color;

        while (!q.isEmpty()) {

            Pair front = q.poll();

            int row = front.row;
            int col = front.col;
            if (row - 1 >= 0 && image[row - 1][col] == oc) {
                image[row - 1][col] = color;
                q.add(new Pair(row - 1, col));
            }
            if (row + 1 < n && image[row + 1][col] == oc) {
                image[row + 1][col] = color;
                q.add(new Pair(row + 1, col));
            }
            if (col - 1 >= 0 && image[row][col - 1] == oc) {
                image[row][col - 1] = color;
                q.add(new Pair(row, col - 1));
            }
            if (col + 1 < m && image[row][col + 1] == oc) {
                image[row][col + 1] = color;
                q.add(new Pair(row, col + 1));
            }
        }

        return image;
    }
}