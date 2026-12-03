class Solution {
    private final int[] DIRS = {-1, 0, 1, 0, -1};
    
    private boolean outBound(int r, int c, char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        return r < 0 || c < 0 || r >= rows || c >= cols;
    }

    private void dfs(int r, int c, char[][] board) {
        // condition
        if (outBound(r, c, board) || board[r][c] != 'O') return;

        // operation
        board[r][c] = 'Y';
        for (int i = 0; i < 4; i++) {
            dfs(r + DIRS[i], c + DIRS[i+1], board);
        }
    }
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        for(int c = 0; c < cols; c++) {
            if(board[0][c] == 'O') dfs(0, c, board);
            if(board[rows-1][c] == 'O') dfs(rows-1, c, board);
        }

        for (int r = 0; r < rows; r++) {
            if (board[r][0] == 'O') dfs(r, 0, board);
            if (board[r][cols-1] == 'O') dfs(r, cols-1, board);
        }

        fill(board, 'O', 'X');
        fill(board, 'Y', 'O');
    }

    private void fill(char[][] board, char og, char chan) {
        for (int i = 0; i < board.length; i++) for (int j = 0; j < board[0].length; j++) if (board[i][j] == og) board[i][j] = chan;
    }
}
