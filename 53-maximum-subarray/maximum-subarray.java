class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int pre = 0;
        int suf = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i < nums.length;i++){
            if(pre < 0) pre = 0;
            if(suf < 0) suf = 0;
            pre += nums[i];
            suf += nums[n-1-i];
            max = Math.max(max,Math.max(pre,suf));

        }
        return max;


        
    }
}