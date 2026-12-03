class Solution {
    private final int[] DIRS = {-1, 0, 1, 0, -1};
    
    private boolean outBound(int r, int c, int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        return r < 0 || c < 0 || r >= rows || c >= cols;
    }

    private int sink(int r, int c, int[][] grid) {
        // condition 
        if (outBound(r, c, grid) || grid[r][c] != 1) return 0;

        // operation
        grid[r][c] = 0;
        int lands = 1;
        for (int i = 0; i < 4; i++) {
            int nr = r + DIRS[i];
            int nc = c + DIRS[i+1];
            lands += sink(nr, nc, grid); 
        }
        return lands;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int macs = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    macs = Math.max(macs, sink(r,c,grid));
                }
            }
        }

        return macs;
    }
}
