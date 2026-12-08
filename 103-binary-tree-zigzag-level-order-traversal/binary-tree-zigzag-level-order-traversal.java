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
    List<List<Integer>> ans = new LinkedList<>();

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null) {
            return new LinkedList<>();
        }
        Queue<TreeNode> q = new LinkedList<>();
        boolean lefttoright = true;
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            List<Integer> list = new LinkedList<>();

            for (int i = 0; i < size; i++) {
                TreeNode temp = q.poll();
                if (lefttoright) {
                    list.addLast(temp.val);
                } else {
                    list.addFirst(temp.val);
                }

                if (temp.left != null) {
                    q.offer(temp.left);
                }

                if (temp.right != null) {
                    q.offer(temp.right);
                }
            }
            lefttoright = !lefttoright;
            ans.add(new LinkedList<>(list));
        }
        return ans;
    }
}