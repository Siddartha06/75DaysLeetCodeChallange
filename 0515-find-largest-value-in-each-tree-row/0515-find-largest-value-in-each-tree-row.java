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
    public List<Integer> largestValues(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> li = new ArrayList<>();
        if(root!= null){
            q.add(root);  //1
        }
      
        while(!q.isEmpty()){
            int size = q.size(); //3 2 
            int max = Integer.MIN_VALUE ;
            for(int i =0;i<size;i++){
                TreeNode temp = q.poll();  //temp = 1
                if(temp.left!= null){
                    q.add(temp.left);
                }
                 if(temp.right!= null){
                    q.add(temp.right);
                }
                if(max < temp.val){
                    max = temp.val;   // max 
                }
            }
            li.add(max);
            
        }
        return li;
    }
}