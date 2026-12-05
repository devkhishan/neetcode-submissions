class Disjoint {
    private final int n;
    private final int[] parent;
    private final int[] rank;

    Disjoint(int n) {
        this.n = n;
        parent = new int[n+1];
        rank = new int[n+1];
        Arrays.setAll(parent, i -> i);
    }

    private int findParent(int u) {
        if (parent[u] == u) {
            return u;
        }
        return parent[u] = findParent(parent[u]);
    }

    private boolean union(int u, int v) {
        int pu = findParent(u);
        int pv = findParent(v);

        if (pu == pv) return false;

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }

        return true;
    }
}

class Solution {
    public int countComponents(int n, int[][] edges) {
        Disjoint dis = new Disjoint(n);
        int count = 0;
        for (int[] edge : edges) {
            if (dis.union(edge[0], edge[1])) {
                count++;
            }
        }
        return n - count;
    }
}
