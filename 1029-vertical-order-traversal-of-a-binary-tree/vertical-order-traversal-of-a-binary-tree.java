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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<Object[]> que = new LinkedList<>();
        que.add(new Object[]{root,0,0});

        while(!que.isEmpty()){
            Object[] cur = que.poll();
            TreeNode node = (TreeNode)cur[0];
            int row = (int)cur[1];
            int col = (int)cur[2];
            if(!map.containsKey(col)) map.put(col,new TreeMap<>());
            if(!map.get(col).containsKey(row)) map.get(col).put(row,new PriorityQueue<>());
            map.get(col).get(row).add(node.val);

            if(node.left != null) que.add(new Object[]{node.left,row+1,col-1});
            if(node.right != null) que.add(new Object[]{node.right,row+1,col+1});

        }
        List<List<Integer>> res = new ArrayList<>();
        for(TreeMap<Integer,PriorityQueue<Integer>> rows :map.values()){
            List<Integer> column = new ArrayList<>();
            for(PriorityQueue<Integer> cols : rows.values()){
                while(!cols.isEmpty()) column.add(cols.poll());
            }
            res.add(column);
        }
        return res;
        
    }
}