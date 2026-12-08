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
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return true;
        Queue<TreeNode> tree = new LinkedList<>();
        tree.add(root.left);
        tree.add(root.right);
        while(!tree.isEmpty()){
            TreeNode n1 = tree.poll();
            TreeNode n2 = tree.poll();
            if (n1 == null && n2 == null) continue;
            if (n1 == null || n2 == null) return false;
            if(n1.val != n2.val) return false;
            tree.add(n1.left);
            tree.add(n2.right);
            tree.add(n1.right);
            tree.add(n2.left);

        }
        return true;
        
    }
}