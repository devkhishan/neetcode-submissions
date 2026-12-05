class Solution {
    record Pair(int node, int dist) {};
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<Pair>> adj = new HashMap<>();
        for (int[] time : times) {
            adj.computeIfAbsent(time[0], r -> new ArrayList<>()).add(new Pair(time[1], time[2]));
        }

        int[] minDist = new int[n + 1];
        Arrays.fill(minDist, Integer.MAX_VALUE);

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.dist(), b.dist()));
        pq.add(new Pair(k, 0));
        minDist[k] = 0;
        minDist[0] = 0;

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int u = curr.node;

            for (Pair v : adj.getOrDefault(u, List.of())) {
                int newDist =curr.dist() + v.dist();
                if (newDist < minDist[v.node()]) {
                    minDist[v.node()] = newDist;
                    pq.offer(new Pair(v.node(), newDist));
                }
            }
        }

        int res = Arrays.stream(minDist).max().getAsInt();
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}
