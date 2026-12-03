class Solution {
    public int[] findOrder(int nc, int[][] pre) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        int[] indegree = new int[nc];

        for (int i = 0; i < pre.length; i++) {
            adj.computeIfAbsent(pre[i][1], k -> new ArrayList<>()).add(pre[i][0]);
            indegree[pre[i][0]]++;
        }

        Queue<Integer> que = new ArrayDeque<>();
        
        for (int i = 0; i < nc; i++) {
            if (indegree[i] == 0) {
                que.offer(i);
            }
        }

        List<Integer> topo = new ArrayList<>();

        while (!que.isEmpty()) {
            int curr = que.poll();
            topo.add(curr);
            for (int nei : adj.getOrDefault(curr, List.of())) {
                if (--indegree[nei] == 0)
                    que.offer(nei);
            }
        }

        return topo.size() != nc ? new int[]{} : topo.stream().mapToInt(Integer::intValue).toArray();
    }
}
