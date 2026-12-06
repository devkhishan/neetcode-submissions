class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        
        
        int a = nums[0], b = Math.max(a, nums[1]);
        for (int i = 2; i < n; i++) b = Math.max(nums[i] + a, (a=b));
        return b;
    }
}
