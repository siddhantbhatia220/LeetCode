class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (int[] p : prerequisites) adj[p[1]].add(p[0]);

        int[] vis = new int[n];
        for (int i = 0; i < n; i++) {
            if (hasCycle(i, adj, vis)) return false;
        }
        return true;
    }

    boolean hasCycle(int u, List<Integer>[] adj, int[] vis) {
        if (vis[u] == 1) return true;
        if (vis[u] == 2) return false;

        vis[u] = 1;
        for (int v : adj[u]) {
            if (hasCycle(v, adj, vis)) return true;
        }
        vis[u] = 2;
        return false;
    }
}
