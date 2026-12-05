class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int top = stack.length() - 1;

            if (top >= 0 &&
                (Math.abs(stack.charAt(top) - ch) == 1 ||
                 Math.abs(stack.charAt(top) - ch) == 25)) {
                stack.deleteCharAt(top);
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna