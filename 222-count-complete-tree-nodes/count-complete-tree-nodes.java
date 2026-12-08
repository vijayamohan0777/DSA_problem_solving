class Solution {

    public int leftHeight(TreeNode root) {
        int height = 0;
        while (root != null) {
            height++;
            root = root.left;
        }
        return height;
    }

    public int rightHeight(TreeNode root) {
        int height = 0;
        while (root != null) {
            height++;
            root = root.right;
        }
        return height;
    }
     //  O(n)
    // int count(TreeNode root){
    //     if(root==null){
    //         return 0;
    //     }
    //     return 1 + count(root.left) +count(root.right);
    // }

    public int countNodes(TreeNode root) { 
        if (root == null) {
            return 0;
        }

        int lh = leftHeight(root);
        int rh = rightHeight(root);
        
        if (lh == rh) { 
            return (1 << lh) - 1;
        }
        
            // return count(root);
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}