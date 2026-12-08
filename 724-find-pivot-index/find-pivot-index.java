class Solution {
    public int pivotIndex(int[] nums) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        int left = 0;
        for(int i = 0; i < nums.length;i++){
            left += nums[i];
            if(sum == left){
               return i;
            }
            sum -= nums[i];

        }
        return -1;
        
    }
}