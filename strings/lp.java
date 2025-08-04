public class lp {

    // Function to print the Longest Palindromic Subsequence
    public static String longestPalindromicSubsequence(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int n = s.length();

        // LCS table
        int[][] dp = new int[n + 1][n + 1];

        // Build LCS dp table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == rev.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Reconstruct the LCS string (which is LPS)
        StringBuilder lps = new StringBuilder();
        int i = n, j = n;

        while (i > 0 && j > 0) {
            if (s.charAt(i - 1) == rev.charAt(j - 1)) {
                lps.append(s.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return lps.reverse().toString(); // reverse since we built it backwards
    }

    public static void main(String[] args) {
        String s1 = "bbbab";
        String s2 = "cbbd";

        System.out.println("Input: " + s1);
        System.out.println("Longest Palindromic Subsequence: " + longestPalindromicSubsequence(s1));

        System.out.println("Input: " + s2);
        System.out.println("Longest Palindromic Subsequence: " + longestPalindromicSubsequence(s2));
    }
}
