class Solution {
    private void genSubs(int ind, int[] nums, List<Integer> curr, List<List<Integer>> res) {
        res.add(new ArrayList<>(curr));
        for (int i = ind; i < nums.length; i++) {
            if (i > ind && nums[i] == nums[i-1]) continue;
            curr.add(nums[i]);
            genSubs(i + 1, nums, curr, res);
            curr.remove(curr.size() - 1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);
        genSubs(0, nums, curr, res);
        return res; 
    }
}
