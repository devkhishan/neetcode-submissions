class Solution {
    private void genParens(List<String> res, StringBuilder curr, int open, int close) {
        // condition
        if (open == 0 && close == 0) {
            res.add(curr.toString());
            return;
        } 

        // operation
        // open parentheses
        if (open > 0 && close > 0) {
            curr.append('(');
            genParens(res, curr, open - 1, close);
            curr.setLength(curr.length() - 1);
        }

        // close parentheses
        if (open < close) {
            curr.append(')');
            genParens(res, curr, open, close - 1);
            curr.setLength(curr.length() - 1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder curr = new StringBuilder();

        genParens(res, curr, n, n);
        return res;
    }
}
