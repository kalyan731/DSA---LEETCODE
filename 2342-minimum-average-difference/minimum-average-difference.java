class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int num:nums){
            sum += num;
        }
        long sum1 = 0;
        int mini = -1;
        long min = Integer.MAX_VALUE;
        for(int i = 0;i < n;i++){
            sum1 += nums[i];
            sum -= nums[i];
            long left = sum1/(i+1);
            
            long right = i == n-1?0:sum/(n-i-1);
            long diff = Math.abs(left-right);
            if(diff < min){
                min = diff;
                mini = i;
            }


            
        }
        return mini;
        
    }
}