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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        traversal(root,res,0);
        return res;
        
    }
    static void traversal(TreeNode cur,List<Integer> res,int lev){
        if(cur == null){
            return;
        }
        if(lev == res.size()){
            res.add(cur.val);
        }
        traversal(cur.right,res,lev+1);
        traversal(cur.left,res,lev+1);
    }
}