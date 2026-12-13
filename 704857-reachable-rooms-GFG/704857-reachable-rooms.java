import java.util.*;

class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
            revAdj.get(gate[1]).add(gate[0]);
        }

        boolean[] visited = new boolean[n + 1];
        Deque<Integer> finishOrder = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, finishOrder);
            }
        }

        int[] sccId = new int[n + 1];
        Arrays.fill(sccId, -1);
        int sccCount = 0;

        while (!finishOrder.isEmpty()) {
            int node = finishOrder.pop();
            if (sccId[node] == -1) {
                dfs2(node, revAdj, sccId, sccCount++);
            }
        }

        int[] outDegree = new int[sccCount];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outDegree[sccId[u]]++;
                }
            }
        }

        int sinkScc = -1;
        int sinkCount = 0;
        for (int i = 0; i < sccCount; i++) {
            if (outDegree[i] == 0) {
                sinkScc = i;
                sinkCount++;
            }
        }

        if (sinkCount != 1) return 0;

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (sccId[i] == sinkScc) ans++;
        }
        return ans;
    }

    private void dfs1(int start, List<List<Integer>> adj, boolean[] visited, Deque<Integer> finishOrder) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (u < 0) {
                finishOrder.push(-u);
                continue;
            }
            if (visited[u]) continue;

            visited[u] = true;
            stack.push(-u);

            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    stack.push(v);
                }
            }
        }
    }

    private void dfs2(int start, List<List<Integer>> revAdj, int[] sccId, int id) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        sccId[start] = id;

        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int v : revAdj.get(u)) {
                if (sccId[v] == -1) {
                    sccId[v] = id;
                    stack.push(v);
                }
            }
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna