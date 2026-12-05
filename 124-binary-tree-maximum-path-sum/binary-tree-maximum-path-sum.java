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
    static int max;
    public int maxPathSum(TreeNode root) {
        max = Integer.MIN_VALUE;
        explor(root);
        return max;

        
    }
    private int explor(TreeNode root){
        if(root == null) return 0; 
        int val = root.val;
        int val1 = Math.max(0,explor(root.left));
        int val2 = Math.max(0,explor(root.right));
        max = Math.max(max,val+val1+val2);
        return val+Math.max(val1,val2);
    }
}