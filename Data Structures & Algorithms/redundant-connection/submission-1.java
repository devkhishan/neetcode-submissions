
class Solution {
    static final class Disjoint {
        int n;
        int[] parent;
        int[] size;

        Disjoint(int n) {
            this.n = n;
            parent = new int[n+1];
            size = new int[n+1];
            Arrays.setAll(parent, i -> i);
            Arrays.fill(size, 1);
        }

        int findParent(int u) {
            if (parent[u] == u) {
                return u;
            }
            return parent[u] = findParent(parent[u]);
        }

        boolean union(int u, int v) {
            int pu = findParent(u);
            int pv = findParent(v);

            if (pu == pv) return false;
            if (size[pu] < size[pv]) {
                parent[pu] = pv;
                size[pv] += size[pu];
            } else if (size[pv] < size[pu]) {
                parent[pv] = pu;
                size[pu] += size[pv];
            } else {
                parent[pv] = pu;
                size[pu] += size[pv];
            }

            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        Disjoint dis = new Disjoint(n);

        for (int[] edge : edges) {
            if (!dis.union(edge[0], edge[1])) {
                return edge;
            }
        }

        return new int[]{};
    }
}
