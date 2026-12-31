import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] ans = new int[n];
        int[] bit = new int[n + 1];

        // Initialize Fenwick tree: every position 1..n starts empty (count = 1)
        for (int i = 1; i <= n; i++) {
            add(bit, i, 1, n);
        }

        int currentEmptyRank = 0; // 0-indexed rank among currently empty slots

        for (int k = 1; k <= n; k++) {
            int remaining = n - k + 1;

            // Move k empty slots forward circularly
            currentEmptyRank = (currentEmptyRank + k) % remaining;

            // Find the 1-based array index of the (currentEmptyRank + 1)-th empty slot
            int targetIdx = findKth(bit, currentEmptyRank + 1, n);

            // Place card k and mark this slot as occupied
            ans[targetIdx - 1] = k;
            add(bit, targetIdx, -1, n);
        }

        ArrayList<Integer> result = new ArrayList<>(n);
        for (int val : ans) {
            result.add(val);
        }
        return result;
    }

    private void add(int[] bit, int idx, int val, int n) {
        for (; idx <= n; idx += idx & -idx) {
            bit[idx] += val;
        }
    }

    // Binary lifting on Fenwick tree to find the k-th empty slot in O(log n)
    private int findKth(int[] bit, int k, int n) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        for (; bitMask > 0; bitMask >>= 1) {
            int nextIdx = idx + bitMask;
            if (nextIdx <= n && bit[nextIdx] < k) {
                idx = nextIdx;
                k -= bit[idx];
            }
        }
        return idx + 1;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna