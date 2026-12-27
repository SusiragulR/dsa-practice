package DynamicProgramming;

public class DP53PalindromePartitioningII {
    public boolean isPalindrome(int i, int j, String s) {
        while(i<=j) {
            if( s.charAt(i) != s.charAt(j) ) return false;
            i++;
            j--;
        }

        return true;
    }

    //recursion
    // public int minCut(String s) {
    //     return recursiveUtil(0, s) - 1;
    // }

    // public int recursiveUtil(int i, String s) {
    //     if(i == s.length()) return 0;

    //     int minNumOfCuts = Integer.MAX_VALUE;

    //     for(int j=i; j<s.length(); j++) {
    //         if( isPalindrome(i, j, s) ) {
    //             minNumOfCuts = Math.min( minNumOfCuts, 1+recursiveUtil(j+1, s) );
    //         }
    //     }

    //     return minNumOfCuts;
    // }

    //memoization
    // public int minCut(String s) {
    //     int[] dp = new int[s.length()];

    //     Arrays.fill( dp, -1);

    //     return recursiveUtil(0, s, dp) - 1;
    // }

    // public int recursiveUtil(int i, String s, int[] dp) {
    //     if(i == s.length()) return 0;

    //     if( dp[i] != -1 ) return dp[i];

    //     int minNumOfCuts = Integer.MAX_VALUE;

    //     for(int j=i; j<s.length(); j++) {
    //         if( isPalindrome(i, j, s) ) {
    //             minNumOfCuts = Math.min( minNumOfCuts, 1+recursiveUtil(j+1, s, dp) );
    //         }
    //     }

    //     return dp[i] = minNumOfCuts;
    // }

    //tabulation
    public int minCut(String s) {
        int l = s.length();
        int[] dp = new int[l+1];

        for(int i=l-1; i>=0; i--) {
            int minNumOfCuts = Integer.MAX_VALUE;

            for(int j=i; j<l; j++) {
                if( isPalindrome(i, j, s) ) {
                    minNumOfCuts = Math.min( minNumOfCuts, 1+dp[j+1] );
                }
            }

            dp[i] = minNumOfCuts;
        }

        return dp[0] - 1;
    }
}
