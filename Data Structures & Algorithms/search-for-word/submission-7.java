class Solution {
    private final int[] DIRS = {-1, 0, 1, 0, -1};
    private boolean outBound(int r, int c, char[][] board) {
        return r < 0 || c < 0 || r >= board.length || c >= board[0].length;
    }
    private boolean dfs(int ind, int r, int c, char[][] board, String word) {
        // condition 
        if (ind == word.length()) return true;
        if (outBound(r, c, board) || board[r][c] != word.charAt(ind)) {
            return false;
        }

        // operation
        char temp = board[r][c];
        board[r][c] = '*';
        for (int i = 0; i < 4; i++) {
            int nr = r + DIRS[i];
            int nc = c + DIRS[i+1];
            if (dfs(ind + 1, nr, nc, board, word)) {
                return true;
            }
        }
        board[r][c] = temp;

        return false;
    }

    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(0, r, c, board, word)) {
                    return true;
                }
            }
        }

        return false;
    }
}
