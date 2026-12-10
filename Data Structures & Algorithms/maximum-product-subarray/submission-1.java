class Solution {
    public int maxProduct(int[] nums) {
        int pref = 1, suff = 1;
        int n = nums.length;
        long macs = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (pref == 0) pref = 1;
            if (suff == 0) suff = 1;

            pref *= nums[i];
            suff *= nums[n-i-1];
            macs = Math.max(macs, Math.max(pref, suff));
        }

        return (int)macs;
    }
}
