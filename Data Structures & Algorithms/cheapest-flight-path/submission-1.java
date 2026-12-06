class Solution {
    record Dest(int to, int cost) {}
    record Stop(int stop, Dest node) {}
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // create adj
        List<Dest>[] adj = new List[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        
        for (int[] flight : flights) {
            adj[flight[0]].add(new Dest(flight[1], flight[2])); 
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<Stop> que = new ArrayDeque<>();
        que.offer(new Stop(0, new Dest(src, 0)));

        while (!que.isEmpty()) {
            Stop curr = que.poll();
            int stop = curr.stop();
            int node = curr.node().to();
            int prevCost = curr.node().cost();

            if (stop > k) continue;
            for (Dest nei : adj[node]) {
                int adjNode = nei.to();
                int cost = nei.cost();

                if (cost + prevCost < dist[adjNode]) {
                    dist[adjNode] = cost + prevCost;
                    que.offer(new Stop(stop + 1, new Dest(adjNode, cost + prevCost)));
                }
            }
        }


        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}