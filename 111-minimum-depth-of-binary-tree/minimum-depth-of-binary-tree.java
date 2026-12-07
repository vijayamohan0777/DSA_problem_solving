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
    int minheight(TreeNode root){
         if(root == null){
            return 0;
         }
          int left=minheight(root.left);
           int right=minheight(root.right);
         if(root.right ==null && root.left!=null){
              return left+1;
         }else if(root.left ==null && root.right!=null){
                return right+1;
         }else{
            return Math.min(left,right) +1;
         }
           
    }
    public int minDepth(TreeNode root) {
        return minheight(root);
    }
}