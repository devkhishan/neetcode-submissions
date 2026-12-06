class Solution {
    record Point(int x, int y) {
        int cost(Point other) {
            return Math.abs(other.x - this.x) + Math.abs(other.y - this.y);
        }
    }
    
    record Node(int cost, Point point) {}
    
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        Point[] tPoints = new Point[n];
        for (int i = 0; i < n; i++) {
            tPoints[i] = new Point(points[i][0], points[i][1]);
        }

        // create adj
        Map<Point, List<Point>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adj.put(tPoints[i], new ArrayList<>());
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    adj.get(tPoints[i]).add(tPoints[j]);
                }
            }
        }

        // perform Prims
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.cost(), b.cost()));
        pq.add(new Node(0, tPoints[0]));
        Set<Point> vis = new HashSet<>();
        int sum = 0;

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int cost = curr.cost();
            Point point = curr.point();

            if(vis.contains(point)) continue;
            vis.add(point);
            sum += cost;

            for (Point nei : adj.get(point)) {
                pq.add(new Node(point.cost(nei), nei));
            }
        }

        return sum;
    }
}
