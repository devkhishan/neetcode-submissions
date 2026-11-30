class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int num : nums) map.merge(num, 1, Integer::sum);

        List<Integer>[] ans = new List[nums.length + 1];
        for (int i = 0; i <= nums.length; i++) {
            ans[i] = new ArrayList<>();
        }
        int[] res = new int[k];

        for (int key : map.keySet()) {
            
            ans[map.get(key)].add(key);
        }

     

        int t = nums.length;
        int tk = 0;
        while (t >= 0 && k > 0) {
            if (!ans[t].isEmpty()) {
                for (int num : ans[t]) {
                    if (k == 0) break;
                    res[tk++] = num;
                    k--;
                }
            }
            t--;
        }

        return res;
    }
}
