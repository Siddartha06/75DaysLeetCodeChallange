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
    public int kthSmallest(TreeNode root, int k) {
        // code here
       ArrayList<Integer> li = new ArrayList<>();
       Queue<TreeNode> q = new LinkedList<>();
       q.add(root);
       
       while(!q.isEmpty()){
           TreeNode temp = q.poll();
           if(temp.left!= null){
               q.add(temp.left);
           }
            if(temp.right!= null){
               q.add(temp.right);
           }
           li.add(temp.val);
       }
       Collections.sort(li);
       if(li.size()< k){
           return -1;
       }
       else {
           return li.get(k-1);
       }
       
        
    }
}