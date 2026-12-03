class Solution {
    private void genComb(int ind, int[] nums, List<Integer> curr, List<List<Integer>> res, int target) {
        // condition
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // operation
        for (int i = ind; i < nums.length; i++) {
            if (i > ind && nums[i] == nums[i-1]) continue;
            if (target >= nums[i]) {
                curr.add(nums[i]);
                genComb(i + 1, nums, curr, res, target - nums[i]);
                curr.remove(curr.size() - 1);
            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);

        genComb(0, candidates, curr, res, target);
        return res;
    }
}
