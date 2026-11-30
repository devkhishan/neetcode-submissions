class Solution {
    public boolean isPalindrome(String s) {
        int[] arr = s.toLowerCase().chars()
            .filter(c -> Character.isLetterOrDigit(c)).toArray();
        int l = 0, r = arr.length - 1;

        while (l < r) {
            if (arr[l++] != arr[r--]) {
                return false;
            }
        }
        return true;
    }
}
