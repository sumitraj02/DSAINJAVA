public class LongestPalindromicSubsequence {

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // Substrings of length 1 are palindromes of length 1
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Build the table from shorter substrings to longer
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = 2 + ((i + 1 <= j - 1) ? dp[i + 1][j - 1] : 0);
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        LongestPalindromicSubsequence lps = new LongestPalindromicSubsequence();

        String input1 = "bbbab";
        String input2 = "cbbd";

        System.out.println("Input: " + input1);
        System.out.println("Longest Palindromic Subsequence Length: " + lps.longestPalindromeSubseq(input1));

        System.out.println("Input: " + input2);
        System.out.println("Longest Palindromic Subsequence Length: " + lps.longestPalindromeSubseq(input2));
    }
}
