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
class Solution {
    public TreeNode searchBST(TreeNode root, int target) {
        if(root == null){
            return null;
        }
        for(TreeNode temp= root;temp!= null;){
            if(temp.val== target){
                return temp;
            }
            else if(temp.val < target ){
                temp= temp.right;
            }
            else {
                temp = temp.left;
            }

        }
        return null;

    }
}