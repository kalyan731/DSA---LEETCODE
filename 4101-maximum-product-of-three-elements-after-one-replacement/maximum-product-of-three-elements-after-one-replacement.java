class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long pmax = 100000;
        long nmax = -100000;
        long max = Integer.MIN_VALUE;
        long a = nums[0];
        long b = nums[1];
        long c = nums[n-2];
        long d = nums[n-1];
        max = Math.max(a*b*pmax,Math.max(a*d*nmax,c*d*pmax));
        return max;
    }
}