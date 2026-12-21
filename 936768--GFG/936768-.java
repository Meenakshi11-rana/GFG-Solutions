class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        int n = presum.length;
              ArrayList<Integer> res = new ArrayList<>();
              res.add(presum[0]);
               for(int i=1;i<n;i++){
                   int ans = presum[i] - presum[i-1];
                   res.add(ans);
               }
               return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna