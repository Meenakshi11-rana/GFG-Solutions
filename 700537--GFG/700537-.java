import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int oddDeg = 0;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 == 1) {
                oddDeg++;
            }
        }

        if (oddDeg != 0 && oddDeg != 2) {
            return 0;
        }

        boolean[] vis = new boolean[V];

        // Start DFS from the first vertex that actually has edges
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                dfs(i, vis, adj);
                break;
            }
        }

        // Check if any vertex with edges was left unvisited
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !vis[i]) {
                return 0;
            }
        }

        return (oddDeg == 0) ? 2 : 1;
    }

    private void dfs(int node, boolean[] vis, ArrayList<ArrayList<Integer>> adj) {
        vis[node] = true;
        for (int nbr : adj.get(node)) {
            if (!vis[nbr]) {
                dfs(nbr, vis, adj);
            }
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna