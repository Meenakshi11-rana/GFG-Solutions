import java.util.*;



class Solution {

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        final int MOD = 1_000_000_007;

        int V = adj.size();



        int[] indegree = new int[V];

        long[] dp = new long[V];



        // Calculate indegree

        for (int i = 0; i < V; i++) {

            for (int node : adj.get(i)) {

                indegree[node]++;

            }

        }



        // Topological sort using BFS

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {

            if (indegree[i] == 0) {

                q.add(i);

            }

        }



        dp[u] = 1;



        while (!q.isEmpty()) {

            int node = q.poll();



            for (int next : adj.get(node)) {

                dp[next] = (dp[next] + dp[node]) % MOD;



                indegree[next]--;



                if (indegree[next] == 0) {

                    q.add(next);

                }

            }

        }



        return (int) dp[v];

    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna