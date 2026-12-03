class Solution {
    private final int[] DIRS = {-1, 0, 1, 0, -1};

    private boolean inBound(int r, int c, int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        return r >= 0 && c >= 0 && r < rows && c < cols;
    }
    public void islandsAndTreasure(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        Deque<int[]> que = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    que.addLast(new int[]{r,c});
                }
            }
        }

        while(!que.isEmpty()) {
            int[] curr = que.removeFirst();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + DIRS[i];
                int nc = c + DIRS[i+1];

                if (inBound(nr, nc, grid) && grid[nr][nc] == Integer.MAX_VALUE) {
                    grid[nr][nc] = grid[r][c] + 1;
                    que.addLast(new int[]{nr, nc});
                }
            }

        }

    }
}
