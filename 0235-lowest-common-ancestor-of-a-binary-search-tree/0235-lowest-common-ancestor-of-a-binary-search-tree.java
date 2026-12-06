/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode ans = null;
    boolean found = false;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null){
            return null;
        }
        if(((root.val> p.val && root.val <q.val)&& found == false) || ((root.val< p.val && root.val >q.val)&& found == false)){
            ans = root;
            found = true;
        }
        else if(root.val == p.val && found == false){
            ans = root;
            found = true;
        }
        else if (root.val == q.val && found == false){
            ans = root;
            found = true;
        }
         else if (root.val > p.val){
            lowestCommonAncestor( root.left, p, q);
         }
         else {
            lowestCommonAncestor( root.right, p, q);
         }
        return ans;
    }
}