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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;
        if(p.val != q.val) return false;
        Queue<TreeNode> Q1 = new LinkedList<>();
        Q1.add(p);
        Q1.add(q);
        while(!Q1.isEmpty()){
            TreeNode N1 = Q1.poll();
            TreeNode N2 = Q1.poll();
            if(N1 == null && N2 == null) continue;
            if(N1 == null || N2 == null) return false;
            if(N1.val != N2.val) return false;
            Q1.add(N1.left);
            Q1.add(N2.left);
            Q1.add(N1.right);
            Q1.add(N2.right);
           

        }
        return true;
    }
}