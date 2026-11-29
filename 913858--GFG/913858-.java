class Solution{
public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    // code here
    int n = adj.size();
    boolean[] vis = new boolean[n];
    Queue<int[]> que = new LinkedList<>();

    que.offer(new int[]{u, 0});
    vis[u] = true;

    while (!que.isEmpty()) {
        int x = que.peek()[0];
        int edges = que.poll()[1];

        for (int y : adj.get(x)) {
            if (y == v) return edges+1;
            if (!vis[y]) {
                que.offer(new int[]{y, edges+1});
                vis[y] = true;
            }
        }
    }

    return -1;
}
}



// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna