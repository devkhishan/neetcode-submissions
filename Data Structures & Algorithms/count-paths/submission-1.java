class Solution {
    public int uniquePaths(int m, int n) {
        int[] prev = new int[n];
        Arrays.fill(prev, 1);

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                prev[c] += prev[c-1];
            }
        }
        
        return prev[n-1];
    }
}
