class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        int[] indegree = new int[numCourses];

        for (int i = 0; i < prerequisites.length; i++) {
            adj.computeIfAbsent(prerequisites[i][0], k -> new ArrayList<>()).add(prerequisites[i][1]);
            indegree[prerequisites[i][1]]++;
        }

        Queue<Integer> que = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                que.offer(i);
            }
        }

        List<Integer> topo = new ArrayList<>();
        while(!que.isEmpty()) {
            int curr = que.poll();
            topo.add(curr);
            for (int nei : adj.getOrDefault(curr, new ArrayList<>())) {
                if (--indegree[nei] == 0) {
                    que.offer(nei);
                }
            }
        }

        return topo.size() == numCourses;
    }
}
