class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
      
        int a = 0, b = nums[0];
        for (int i = 1; i < n-1; i++) b = Math.max(a + nums[i], (a=b));
        
        int c = 0, d = nums[1];
        for (int i = 2; i < n; i++) d = Math.max(c + nums[i], (c=d));

        return Math.max(b, d);
    }
}
