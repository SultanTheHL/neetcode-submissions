class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1) return false;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int[] e: edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        Set<Integer> visited = new HashSet<>();
        dfs(0, graph, visited);
        return visited.size() == n;
    }

    private void dfs(int node, List<List<Integer>> graph, Set<Integer> visited) {
        if(visited.contains(node)) return;
        visited.add(node);
        for(int neighbor: graph.get(node)) {
            dfs(neighbor, graph, visited);
        }
    }


}
