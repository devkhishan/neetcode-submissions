class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int l = 0, r = n-1;

        while (l < r) {
            int twoSum = numbers[l] + numbers[r];
            if (twoSum == target) break;
            else if (twoSum > target) r--;
            else l++;
        }    

        return new int[]{l + 1, r + 1};
    }
}
