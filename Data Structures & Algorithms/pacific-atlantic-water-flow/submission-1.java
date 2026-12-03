class Solution {
    private final record Cell(int row, int col) {};
    private final int[] DIRS = {-1, 0, 1, 0, -1};

    private boolean outBound(int r, int c, int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        return r < 0 || c < 0 || r >= rows || c >= cols;
    }

    private void dfs(int r, int c, Set<Cell> visit, int prevHeight, int[][] heights) {
        // condition 
        if (outBound(r, c, heights) || visit.contains(new Cell(r, c)) || heights[r][c] < prevHeight) return;

        // operation 
        visit.add(new Cell(r, c));
        for (int i = 0; i < 4; i++) {
            dfs(r + DIRS[i], c + DIRS[i+1], visit, heights[r][c], heights);
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        Set<Cell> pac = new HashSet<>(), atl = new HashSet<>();

        for (int c = 0; c < cols; c++) {
            dfs(0, c, pac, heights[0][c], heights);
            dfs(rows-1, c, atl, heights[rows-1][c], heights);
        }

        for (int r = 0; r < rows; r++) {
            dfs(r, 0, pac, heights[r][0], heights);
            dfs(r, cols-1, atl, heights[r][cols-1], heights);
        }

        List<List<Integer>> res = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = new Cell(r, c);
                if (pac.contains(cell) && atl.contains(cell)) {
                    res.add(List.of(r, c));
                }
            }
        }

        return res;
    }
}
