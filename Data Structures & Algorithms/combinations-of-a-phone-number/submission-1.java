class Solution {
    private final String[] map = {
        "",
        "", "abc", "def",
        "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
    };

    private void genComb(int ind, String digits, StringBuilder curr, List<String> res) {
        // condition
        if (curr.length() == digits.length()) {
            res.add(curr.toString());
            return;
        }

        // operation 
        int mInd = digits.charAt(ind) - '0';
        for (char ch : map[mInd].toCharArray()) {
            curr.append(ch);
            genComb(ind + 1, digits, curr, res);
            curr.setLength(curr.length()-1);
        }
    }

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.isEmpty()) return res;
        
        StringBuilder curr = new StringBuilder();

        genComb(0, digits, curr, res);
        return res;
    }
}
