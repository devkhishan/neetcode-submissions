class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n; ++i) {
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int l = i + 1, r = n - 1;
            while (l < r) {
                int threeSum = nums[i] + nums[l] + nums[r];
                if (threeSum == 0) {
                    res.add(List.of(nums[i], nums[l], nums[r]));
                    l+=1;
                    while (l < r && nums[l] == nums[l-1]) l++;
                } else if (threeSum > 0) {
                    r--;
                } else {
                    l++;
                }
            }
        }

        return res;
    }
}
