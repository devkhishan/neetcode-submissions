class Solution {
    public int swimInWater(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] DIRS = new int[]{-1, 0, 1, 0, -1};
        boolean[][] vis = new boolean[rows][cols];

        PriorityQueue<Object[]> pq = new PriorityQueue<>((a,b) -> Integer.compare((int)a[0], (int)b[0]));

        pq.offer(new Object[]{grid[0][0], new int[]{0,0}});

        while(!pq.isEmpty()) {
            Object[] curr = pq.poll();
            int height = (int) curr[0];
            int[] cell = (int[]) curr[1];

            if (vis[cell[0]][cell[1]]) continue;
            vis[cell[0]][cell[1]] = true;

            if (cell[0] == rows-1 && cell[1] == cols-1) return height;

            for (int i = 0; i < 4; i++) {
                int nr = cell[0] + DIRS[i];
                int nc = cell[1] + DIRS[i+1];
                
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    pq.offer(new Object[]{Math.max(height, grid[nr][nc]), new int[]{nr, nc}});
                }
            }
        }

        return -1;
    }
}
