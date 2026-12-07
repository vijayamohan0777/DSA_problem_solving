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
    PriorityQueue<Long> max=new PriorityQueue<>(Collections.reverseOrder()); 
    public long kthLargestLevelSum(TreeNode root, int k) {
        Queue<TreeNode> q=new LinkedList<>();
        if(root!=null){
            q.offer(root);
        }
        
        while(!q.isEmpty()){
            int size=q.size();
              long sum=0;
          for(int i=0;i<size;i++){
            TreeNode temp=q.poll();

            sum+=temp.val;

            if(temp.left!=null){
                q.offer(temp.left);
            }
            if(temp.right !=null){
                q.offer(temp.right);
            }
          }
          max.add((long)sum);
        }
        if(max.size() < k){
            return -1;
        }
        for(int i=0;i<k-1;i++){
            max.poll();
        }
        return max.peek();
    }
}