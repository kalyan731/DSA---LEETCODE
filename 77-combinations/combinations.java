class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
       
        permutation(1,n,cur,res,k);
        return res;
        
    }
    static void permutation(int s,int n,List<Integer> cur,List<List<Integer>> res,int k){
        if(cur.size() == k){
            res.add(new ArrayList<>(cur));
            return;
        }
        int need = k - cur.size();
        for(int i = s;i <= n - need+1;i++){
            cur.add(i);
            permutation(i+1,n,cur,res,k);
            cur.remove(cur.size()-1);
            

        }
    }
}