class Solution {
    private void dfs(String node, Deque<String> res, Map<String, PriorityQueue<String>> adj) {
        PriorityQueue<String> neis = adj.get(node);

        while (neis != null && !neis.isEmpty()) {
            String nei = neis.poll();
            dfs(nei, res, adj);
        }

        res.push(node);
    }
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();

        for (List<String> ticket : tickets) {
            adj.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).offer(ticket.get(1));
        }

        Deque<String> res = new ArrayDeque<>();

        dfs("JFK", res, adj);

        return new ArrayList<>(res);
    }
}
