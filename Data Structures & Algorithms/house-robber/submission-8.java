class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        
        
        int a = 0, b = nums[0];
        for (int i = 1; i < n; i++) b = Math.max(nums[i] + a, (a=b));
        return b;
    }
}
