class Solution {
    // Helper function to check if s2 is a predecessor of s1 (s1 has 1 extra char)
    private boolean compare(String s1, String s2) {
        if (s1.length() != s2.length() + 1) {
            return false;
        }
        
        int first = 0;  // Pointer for longer string (s1)
        int second = 0; // Pointer for shorter string (s2)
        
        while (first < s1.length()) {
            if (second < s2.length() && s1.charAt(first) == s2.charAt(second)) {
                first++;
                second++;
            } else {
                first++; // Skip the 1 mismatched character in s1
            }
        }
        
        // Valid only if both pointers reached the exact end of their strings
        return first == s1.length() && second == s2.length();
    }

    public int longestStrChain(String[] words) {
        int n = words.length;
        
        // Step 1: Sort the array by string length
        Arrays.sort(words, Comparator.comparingInt(String::length));
        
        // Step 2: Standard LIS tabulation array
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        
        int maxi = 1;
        
        for (int i = 0; i < n; i++) {
            for (int prev = 0; prev < i; prev++) {
                if (compare(words[i], words[prev]) && 1 + dp[prev] > dp[i]) {
                    dp[i] = 1 + dp[prev];
                }
            }
            if (dp[i] > maxi) {
                maxi = dp[i];
            }
        }
        
        return maxi;
    }
}
