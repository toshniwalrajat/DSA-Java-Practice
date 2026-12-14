
class Solution {

    public int longestCommonSubsequence(String text1, String text2) {

        int m = text1.length();
        int n = text2.length();

        // Create DP array
        int[][] dp = new int[m + 1][n + 1];

        // Traverse both strings
        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                // If characters match
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {

                    // Add 1 to diagonal value
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                }

                else {

                    // Take maximum from top and left
                    dp[i][j] = Math.max(
                        dp[i - 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        // Return LCS length
        return dp[m][n];
    }
}
