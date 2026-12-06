class Solution {
    private void dfs(String node, LinkedList<String> res, Map<String, PriorityQueue<String>> adj) {
        PriorityQueue<String> neis = adj.get(node);

        while (neis != null && !neis.isEmpty()) {
            String nei = neis.poll();
            dfs(nei, res, adj);
        }

        res.addFirst(node);
    }
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();

        for (List<String> ticket : tickets) {
            adj.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).offer(ticket.get(1));
        }

        LinkedList<String> res = new LinkedList<>();

        dfs("JFK", res, adj);

        return res;
    }
}
