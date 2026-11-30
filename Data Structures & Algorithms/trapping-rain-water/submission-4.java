class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int res = 0;
        int l = 0, r = n-1;
        int lm = height[l], rm = height[r];

        while (l < r) {
            int curr = 0;
            if (lm < rm) {
                l++;
                curr = lm - height[l];
                if (curr > 0) {
                    res += curr;
                }
                lm = Math.max(lm , height[l]);
            } else {
                r--;
                curr = rm - height[r];
                if (curr > 0) {
                    res += curr;
                }
                rm = Math.max(rm, height[r]);
            }
        }

        return res;
    }
}
