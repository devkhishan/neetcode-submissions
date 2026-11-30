class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());

        int maxCount = 0;

        for (int num : nums) {
            if (!set.contains(num - 1)) {
                int count = 1;
                int curr = num;
                while (set.contains(++curr)) {
                    count++;
                }
    
                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
}
