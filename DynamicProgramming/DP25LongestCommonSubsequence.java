package DynamicProgramming;

public class DP25LongestCommonSubsequence {
    //Recursion
    // public int longestCommonSubsequence(String text1, String text2) {
    //     return recursiveUtil( text1.length()-1, text2.length()-1, text1, text2 );
    // }

    // public int recursiveUtil( int ind1, int ind2, String text1, String text2 ) {
    //     if(ind1<0 || ind2<0) return 0;

    //     //match case
    //     if( text1.charAt(ind1) == text2.charAt(ind2) ) {
    //         return 1 + recursiveUtil( ind1-1, ind2-1, text1, text2 );
    //     }

    //     //not-match case
    //     return Math.max(
    //         recursiveUtil( ind1-1, ind2, text1, text2 ),
    //         recursiveUtil( ind1, ind2-1, text1, text2 )
    //     );
    // }

    //Memoisation
    // public int longestCommonSubsequence(String text1, String text2) {
    //     int[][] dp = new int[text1.length()][text2.length()];

    //     for( int[] arr: dp ) Arrays.fill( arr, -1 );

    //     return recursiveUtil( text1.length()-1, text2.length()-1, text1, text2, dp );
    // }

    // public int recursiveUtil( int ind1, int ind2, String text1, String text2, int[][] dp ) {
    //     if(ind1<0 || ind2<0) return 0;

    //     if( dp[ind1][ind2] != -1 ) return dp[ind1][ind2];

    //     //match case
    //     if( text1.charAt(ind1) == text2.charAt(ind2) ) {
    //         dp[ind1][ind2] = 1 + recursiveUtil( ind1-1, ind2-1, text1, text2, dp );
    //         return dp[ind1][ind2];
    //     }

    //     //not-match case
    //     dp[ind1][ind2] = Math.max(
    //         recursiveUtil( ind1-1, ind2, text1, text2, dp ),
    //         recursiveUtil( ind1, ind2-1, text1, text2, dp )
    //     );

    //     return dp[ind1][ind2];
    // }

    //Tabulation
    // public int longestCommonSubsequence(String text1, String text2) {
    //     int l1 = text1.length();
    //     int l2 = text2.length();

    //     int[][] dp = new int[l1][l2];

    //     //base cases:
    //     dp[0][0] = text1.charAt(0) == text2.charAt(0) ? 1 : 0;

    //     for( int ind2=1; ind2<l2; ind2++ ) {
    //         dp[0][ind2] = text1.charAt(0) == text2.charAt(ind2) ? 1 : dp[0][ind2-1];
    //     }

    //     for( int ind1=1; ind1<l1; ind1++ ) {
    //         dp[ind1][0] = text1.charAt(ind1) == text2.charAt(0) ? 1 : dp[ind1-1][0];
    //     }

    //     for( int ind1=1; ind1<l1; ind1++ ) {
    //         for( int ind2=1; ind2<l2; ind2++ ) {
    //             //match case
    //             if( text1.charAt(ind1) == text2.charAt(ind2) ) {
    //                 dp[ind1][ind2] = 1 + dp[ind1-1][ind2-1];
    //             }
    //             else {
    //                 //not-match case
    //                 dp[ind1][ind2] = Math.max(
    //                     dp[ind1-1][ind2],
    //                     dp[ind1][ind2-1]
    //                 );
    //             }
    //         }
    //     }

    //     return dp[l1-1][l2-1];
    // }

    //Space-reduction
    // public int longestCommonSubsequence(String text1, String text2) {
    //     int l1 = text1.length();
    //     int l2 = text2.length();

    //     int[] prevRow = new int[l2];

    //     //base cases:
    //     prevRow[0]= text1.charAt(0) == text2.charAt(0) ? 1 : 0;

    //     for( int ind2=1; ind2<l2; ind2++ ) {
    //         prevRow[ind2] = text1.charAt(0) == text2.charAt(ind2) ? 1 : prevRow[ind2-1];
    //     }

    //     for( int ind1=l1-1; ind1>=1; ind1-- ) {
    //         for( int ind2=l2-1; ind2>=1; ind2-- ) {
    //             //match case
    //             if( text1.charAt(ind1) == text2.charAt(ind2) ) {
    //                 prevRow[ind2] = 1 + prevRow[ind2-1];
    //             }
    //             else {
    //                 //not-match case
    //                 prevRow[ind2] = Math.max(
    //                     prevRow[ind2],
    //                     prevRow[ind2-1]
    //                 );
    //             }
    //         }
    //     }

    //     return prevRow[l2-1];
    // }
    //Struggling with handling the base case in space-reduction in above case
    //So, trying an index shifting approach in tabulation which can be used in space-reduction too

    //Index shifted Tabulation
    //dp[l1+1][l2+1]
    //0th row and 0th column will be considered negatives and can be populated as 0 as per the base case
    // public int longestCommonSubsequence(String text1, String text2) {
    //     int l1 = text1.length();
    //     int l2 = text2.length();

    //     int[][] dp = new int[l1+1][l2+1];

    //     //base cases:
    //     for( int ind2=0; ind2<l2; ind2++ ) dp[0][ind2] = 0;
    //     for( int ind1=0; ind1<l1; ind1++ ) dp[ind1][0] = 0;

    //     for( int ind1=1; ind1<=l1; ind1++ ) {
    //         for( int ind2=1; ind2<=l2; ind2++ ) {
    //             //match case
    //             if( text1.charAt(ind1-1) == text2.charAt(ind2-1) ) {
    //                 dp[ind1][ind2] = 1 + dp[ind1-1][ind2-1];
    //             }
    //             else {
    //                 //not-match case
    //                 dp[ind1][ind2] = Math.max(
    //                     dp[ind1-1][ind2],
    //                     dp[ind1][ind2-1]
    //                 );
    //             }
    //         }
    //     }

    //     return dp[l1][l2];
    // }

    //Space reduction out of Index shifted Tabulation
    public int longestCommonSubsequence(String text1, String text2) {
        int l1 = text1.length();
        int l2 = text2.length();

        int[] prev = new int[l2+1];

        for( int ind1=1; ind1<=l1; ind1++ ) {
            int[] curr = new int[l2+1];
            for( int ind2=1; ind2<=l2; ind2++ ) {
                //match case
                if( text1.charAt(ind1-1) == text2.charAt(ind2-1) ) {
                    curr[ind2] = 1 + prev[ind2-1];
                }
                else {
                    //not-match case
                    curr[ind2] = Math.max(
                            prev[ind2],
                            curr[ind2-1]
                    );
                }
            }

            prev = curr;
        }

        return prev[l2];
    }
}
