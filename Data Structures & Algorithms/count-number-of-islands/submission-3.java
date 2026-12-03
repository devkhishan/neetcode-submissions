class Solution {
    private final int[] DIRS = {-1,0,1,0,-1};
    private boolean outBound(int r, int c, char[][] grid) {
        return r < 0 || c < 0 || r >= grid.length || c >= grid[0].length;
    }

    private void sink(int r, int c, char[][] grid) {
        // condition 
        if (outBound(r, c, grid) || grid[r][c] != '1') return;

        // operation
        grid[r][c] = '0';
        for (int i = 0; i < 4; i++) {
            int nr = r + DIRS[i];
            int nc = c + DIRS[i+1];
            sink(nr, nc, grid);
        }
    }
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    sink(r, c, grid);
                }
            }
        }

        return islands;
    }
}
