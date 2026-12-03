class Solution {
    List<List<String>> res;
    boolean[] col;  
    boolean[] diag1;
    boolean[] diag2;
    int[] queenCol;

    private List<String> buildBoard(int n) {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[queenCol[r]] = 'Q';
            board.add(new String(row));
        }

        return board;
    }

    private void place(int r, int n) {
        // condition 
        if (r == n) {
            res.add(buildBoard(n));
            return;
        }

        // operation
        for (int c = 0; c < n; c++) {
            if (col[c] || diag1[r+c] || diag2[(r-c) + (n-1)]) continue;

            col[c] = true;
            diag1[r+c] = true;
            diag2[(r-c) + (n-1)] = true;
            queenCol[r] = c;

            place(r + 1, n);

            col[c] = false;
            diag1[r+c] = false;
            diag2[(r-c) + (n-1)] = false;
        }
    }
    public List<List<String>> solveNQueens(int n) {
        res = new ArrayList<>(); 
        col = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        queenCol = new int[n];

        place(0, n);

        return res;
    }
}
