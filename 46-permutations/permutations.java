class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        boolean us[] = new boolean[nums.length];
        permutation(nums,cur,res,us);
        return res;
        
    }
    static void permutation(int nums[],List<Integer> cur,List<List<Integer>> res,boolean us[]){
        if(cur.size() == nums.length){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i = 0;i < nums.length;i++){
            if(us[i]) continue;
            us[i] = true;
            cur.add(nums[i]);
            permutation(nums,cur,res,us);
            cur.remove(cur.size()-1);
            us[i] = false;

        }
    }
}