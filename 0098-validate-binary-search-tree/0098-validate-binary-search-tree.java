/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 class pair {
    Long max;
    Long min;
    pair(Long max,Long min){
        this.max = max;
        this.min= min;
    }
}

class Solution {
    boolean flag = true;

    public boolean isValidBST(TreeNode root) {
        flag = true;
        minMax(root);
        return flag;
    }

    pair minMax(TreeNode root){
        if(root == null){
            return new pair(Long.MIN_VALUE,Long.MAX_VALUE);
        }
        pair lst = minMax(root.left);
        pair rst = minMax(root.right);
        Long max= Math.max(root.val,Math.max(lst.max,rst.max));
        Long min= Math.min(root.val,Math.min(lst.min,rst.min));

        if(lst.max >= root.val || rst.min <= root.val){
            flag = false;
        }
        return new pair(max,min);
        
    }
}