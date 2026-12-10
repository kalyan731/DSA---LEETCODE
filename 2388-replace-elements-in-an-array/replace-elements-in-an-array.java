class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i < n;i++){
            map.put(nums[i],i);
        }
        for(int k = 0;k < operations.length;k++){
            int ind = map.remove(operations[k][0]);
            nums[ind] = operations[k][1];
            map.put(operations[k][1],ind);
        }
        /*int j = 0,i = 0;
        while(j < operations.length){
            i = i %n;
            if(nums[i] == operations[j][0]){
                nums[i] = operations[j][1];
                j++;
            }
            i++;
        }*/
       
        return nums;
        
    }
}