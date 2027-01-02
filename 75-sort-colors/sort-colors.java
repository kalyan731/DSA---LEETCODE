class Solution {
    public void sortColors(int[] nums) {
        int j = -1;
        int o = 0;
        int t = 0;
       
        for(int i = 0;i < nums.length;i++){
            if(nums[i] == 0){
                j++;
                nums[j] = 0;
                
            }else if(nums[i] == 1){
                o++;
            }else{
                t++;
            }
        }
        for(int i = 0;i < o;i++){
            j++;
            nums[j] = 1;
           
        }
        for(int i = 0;i < t;i++){
            j++;
            nums[j] = 2;
            
        }
    }
}