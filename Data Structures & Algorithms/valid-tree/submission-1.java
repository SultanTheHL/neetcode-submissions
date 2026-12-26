class Solution {
    public boolean validTree(int n, int[][] edges) {
        // 1. A tree with n nodes MUST have exactly n - 1 edges
        if (edges.length != n - 1) return false;

        // Build undirected adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]); // BOTH directions!
        }

        // 2. Check if all n nodes are reachable from node 0
        Set<Integer> visited = new HashSet<>();
        dfs(0, graph, visited);

        return visited.size() == n;
    }

    private void dfs(int node, List<List<Integer>> graph, Set<Integer> visited) {
        if (visited.contains(node)) return;
        visited.add(node);
        for (int neighbor : graph.get(node)) {
            dfs(neighbor, graph, visited);
        }
    }
}