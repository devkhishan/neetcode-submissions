class Solution {
    private void genPerms(int[] nums, List<Integer> curr, List<List<Integer>> res, boolean[] vis) {
        // condition 
        if (curr.size() == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        //operation
        for (int i = 0; i < nums.length; i++) {
            if (!vis[i]) {
                vis[i] = true;
                curr.add(nums[i]);
                genPerms(nums, curr, res, vis);
                vis[i] = false;
                curr.remove(curr.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];
        genPerms(nums, curr, res, vis);
        return res;
    }
}
