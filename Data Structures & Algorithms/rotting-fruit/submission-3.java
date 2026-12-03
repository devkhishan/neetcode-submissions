class Solution {
    private final int[] DIRS = {-1, 0, 1, 0, -1};
    private boolean outBound(int r, int c, int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        return r < 0 || c < 0 || r >= rows || c >= cols;
    }
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        Deque<int[]> que = new ArrayDeque<>();
        int freshOranges = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    que.addLast(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshOranges++;
                }
            }
        }

        int ans = 0;

        while (!que.isEmpty()) {
            int[] curr = que.removeFirst();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + DIRS[i];
                int nc = c + DIRS[i+1];     
                if (!outBound(nr, nc, grid) && grid[nr][nc] == 1) {
                    freshOranges--;
                    grid[nr][nc] = (grid[r][c] == 2) ? -1 : grid[r][c] - 1;
                    ans = Math.min(ans, grid[nr][nc]);
                    que.add(new int[]{nr, nc});
                }
            }
        }

        return freshOranges == 0 ? -ans : -1;
    }
}
