class Solution {
    private void genSubs(int ind, int[] nums, List<Integer> curr,  List<List<Integer>> res) {
        if (ind == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        res.add(new ArrayList<>(curr));
        for (int i = ind; i < nums.length; i++) {
            curr.add(nums[i]);
            genSubs(i + 1, nums, curr, res);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        genSubs(0, nums, curr, res);
        return res;
    }
}
