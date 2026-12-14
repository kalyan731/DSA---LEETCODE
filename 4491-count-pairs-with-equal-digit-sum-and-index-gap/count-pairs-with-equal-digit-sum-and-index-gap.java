class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long c = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i < n;i++){
            if(i - d >= 0){
                int su = sumOfDigits(nums[i-d]);
                map.put(su,map.getOrDefault(su,0)+1);
            }
            int val = sumOfDigits(nums[i]);
            c += map.getOrDefault(val,0);
        }
        return c;

        
    }
    static int sumOfDigits(int a) {
        int sum = 0;
        a = Math.abs(a);
        while (a > 0) {
            sum += a % 10;  
            a /= 10;        
        }
        return sum;
    }
    
}