public class Solution {

    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int[][] dp = new int[n + 1][m + 1];

        // Tabulation
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][m];
    }

    // Main method to test the function
    public static void main(String[] args) {
        Solution sol = new Solution();

        String text1 = "abcde";
        String text2 = "ace";

        int lcsLength = sol.longestCommonSubsequence(text1, text2);

        System.out.println("Text1: " + text1);
        System.out.println("Text2: " + text2);
        System.out.println("Longest Common Subsequence Length: " + lcsLength);
    }
}
