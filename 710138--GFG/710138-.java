import java.util.*;

class Solution {
    public boolean isTree(int V, int[][] edges) {
        // A valid tree with V vertices must have exactly V - 1 edges
        if (edges.length != V - 1) {
            return false;
        }

        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            // Check for self-loops
            if (u == v) return false;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // BFS to check if all vertices are connected
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        visited[0] = true;
        int visitedCount = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            visitedCount++;

            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        return visitedCount == V;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna