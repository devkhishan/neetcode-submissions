class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int[] edge: edges) {
            adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        boolean[] vis = new boolean[n];

        Queue<int[]> que = new ArrayDeque<>();
        que.add(new int[]{0, -1});

        while(!que.isEmpty()) {
            int[] curr = que.poll();
            int node = curr[0];
            int parent = curr[1];
            vis[node] = true;

            for(int child : adj.getOrDefault(node, List.of())) {
                if (child != parent) {
                    if (vis[child]) return false;
                    que.offer(new int[]{child, node});
                }
            }
        }

        return IntStream.range(0, n).allMatch(i -> vis[i]);
        
    }
}
