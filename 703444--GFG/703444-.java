import java.util.*;

class Solution {
    int getMinDiff(int[] arr, int k) {
        int n = arr.length;

        if (n == 1) {
            return 0;
        }

        Arrays.sort(arr);

        int answer = arr[n - 1] - arr[0];

        for (int i = 0; i < n - 1; i++) {
            // Skip if decreasing arr[i + 1] would make it negative
            if (arr[i + 1] - k < 0) {
                continue;
            }

            int minHeight = Math.min(arr[0] + k, arr[i + 1] - k);
            int maxHeight = Math.max(arr[i] + k, arr[n - 1] - k);

            answer = Math.min(answer, maxHeight - minHeight);
        }

        return answer;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna