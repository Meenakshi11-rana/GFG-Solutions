import java.util.*;

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        if (V == 0) return 0;

        int[] firstPass = bfs(0, V, adj);
        int farthestNode = firstPass[0];

        int[] secondPass = bfs(farthestNode, V, adj);
        return secondPass[1];
    }

    // Returns {farthestVertex, distanceFromStart}
    private int[] bfs(int start, int V, ArrayList<ArrayList<Integer>> adj) {
        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        dist[start] = 0;
        queue.offer(start);

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    queue.offer(next);

                    if (dist[next] > maxDist) {
                        maxDist = dist[next];
                        farthestNode = next;
                    }
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna