class Solution {
    private boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start++) != s.charAt(end--)) {
                return false;
            }
        }
        return true;
    }

    private void genParts(int start, String s, List<String> curr, List<List<String>> res) {
        // condition 
        if (start == s.length()) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // operation
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                curr.add(s.substring(start, end + 1));
                genParts(end + 1, s, curr, res);
                curr.remove(curr.size() - 1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        List<String> curr = new ArrayList<>();

        genParts(0, s, curr, res);
        return res;
    }
}
