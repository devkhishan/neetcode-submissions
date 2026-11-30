class Solution {
    public boolean isPalindrome(String s) {
        int[] arr = s.chars()
                    .filter(c -> Character.isLetterOrDigit(c))
                    .map(Character::toLowerCase)
                    .toArray();
        
        return IntStream.range(0, arr.length/2)
                        .allMatch(i -> arr[i] == arr[arr.length - i - 1]);
    }
}
