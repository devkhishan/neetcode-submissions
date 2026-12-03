class Solution {
    private void genComb(int ind, int[] nums, List<Integer> curr, List<List<Integer>> res, int target) {
        // condition
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // operation
        for (int i = ind; i < nums.length; i++) {
            if (target >= nums[i]) {
                curr.add(nums[i]);
                genComb(i, nums, curr, res, target - nums[i]);
                curr.remove(curr.size()-1);
            }
        }
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        genComb(0, nums, curr, res, target);
        return res; 
    }
}
