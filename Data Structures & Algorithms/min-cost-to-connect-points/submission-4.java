class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] minDist = new int[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;
        
        int total = 0;
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            // choose u
            int u = -1;
            for (int x = 0; x < n; x++) {
                if (!vis[x] && (u == -1 || minDist[x] < minDist[u])) {
                    u = x;
                }
            }

            total += minDist[u];
            vis[u] = true;

            // choose v 
            for (int v = 0; v < n; v++) {
                if (!vis[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]);
                    if (dist < minDist[v]) {
                        minDist[v] = dist;
                    }
                }
            }

        }

        return total;
    }
}
