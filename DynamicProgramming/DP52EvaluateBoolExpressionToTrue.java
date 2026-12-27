package DynamicProgramming;

public class DP52EvaluateBoolExpressionToTrue {
    private static int MOD = 1_000_000_007;

    //recursion
    // public int countWays(String s) {
    //     return recursivelyCountWays(0, s.length()-1, 1, s);
    // }

    // public int recursivelyCountWays(int i, int j, int isTrue, String s) {
    //     if(i>j) return 0;

    //     if(i==j) {
    //         if( isTrue==1 ) {
    //             return s.charAt(i)=='T' ? 1 : 0;
    //         } else {
    //             return s.charAt(i)=='F' ? 1 : 0;
    //         }
    //     }

    //     int count = 0;

    //     for(int ind=i+1; ind<j; ind+=2) {
    //         //left-true
    //         int lt = recursivelyCountWays( i, ind-1, 1, s);
    //         //left-false
    //         int lf = recursivelyCountWays( i, ind-1, 0, s);
    //         //right-true
    //         int rt = recursivelyCountWays( ind+1, j, 1, s);
    //         //right-false
    //         int rf = recursivelyCountWays( ind+1, j, 0, s);

    //         if(isTrue == 1) {
    //             if( s.charAt(ind) == '&' ) {
    //                 count += (lt*rt);
    //             } else if ( s.charAt(ind) == '|' ) {
    //                 count += (lt*rt) + (lt*rf) + (lf*rt);
    //             } else {
    //                 count += (lt*rf) + (lf*rt);
    //             }
    //         } else {
    //             if( s.charAt(ind) == '&' ) {
    //                 count += (lt*rf) + (lf*rt) + (lf*rf);
    //             } else if ( s.charAt(ind) == '|' ) {
    //                 count += (lf*rf);
    //             } else {
    //                 count += (lt*rt) + (lf*rf);
    //             }
    //         }

    //     }

    //     return count;
    // }

    //memoization
    // public int countWays(String s) {
    //     int l = s.length();

    //     int[][][] dp = new int[l][l][2];

    //     for(int[][] row: dp) for(int[] set: row) Arrays.fill( set, -1 );

    //     return recursivelyCountWays(0, l-1, 1, s, dp);
    // }

    // public int recursivelyCountWays(int i, int j, int isTrue, String s, int[][][] dp) {
    //     if(i>j) return 0;

    //     if(i==j) {
    //         if( isTrue==1 ) {
    //             return s.charAt(i)=='T' ? 1 : 0;
    //         } else {
    //             return s.charAt(i)=='F' ? 1 : 0;
    //         }
    //     }

    //     if( dp[i][j][isTrue] != -1 ) return dp[i][j][isTrue];

    //     long count = 0;

    //     for(int ind=i+1; ind<j; ind+=2) {
    //         //left-true
    //         long lt = recursivelyCountWays( i, ind-1, 1, s, dp);
    //         //left-false
    //         long lf = recursivelyCountWays( i, ind-1, 0, s, dp);
    //         //right-true
    //         long rt = recursivelyCountWays( ind+1, j, 1, s, dp);
    //         //right-false
    //         long rf = recursivelyCountWays( ind+1, j, 0, s, dp);

    //         if(isTrue == 1) {
    //             if( s.charAt(ind) == '&' ) {
    //                 count = ( count+(lt*rt) ) % MOD;
    //             } else if ( s.charAt(ind) == '|' ) {
    //                 count = ( count+(lt*rt)+(lt*rf)+(lf*rt) ) % MOD;
    //             } else {
    //                 count = ( count+(lt*rf)+(lf*rt) ) % MOD;
    //             }
    //         } else {
    //             if( s.charAt(ind) == '&' ) {
    //                 count = ( count+(lt*rf)+(lf*rt)+(lf*rf) ) % MOD;
    //             } else if ( s.charAt(ind) == '|' ) {
    //                 count = ( count+(lf*rf) ) % MOD;
    //             } else {
    //                 count = ( count+(lt*rt)+(lf*rf) ) % MOD;
    //             }
    //         }

    //     }

    //     return dp[i][j][isTrue] = (int) count;
    // }

    //tabulation
    public int countWays(String s) {
        int l = s.length();

        int[][][] dp = new int[l][l][2];

        //second base case (i==j):
        for(int ind=0; ind<=l-1; ind++) {
            dp[ind][ind][0] = s.charAt(ind)=='F' ? 1 : 0;
            dp[ind][ind][1] = s.charAt(ind)=='T' ? 1 : 0;
        }
        //first base case is already handled

        for(int i=l-1; i>=0; i--) {
            for(int j=i+1; j<l; j++) {
                for(int isTrue=0; isTrue<=1; isTrue++) {
                    long count = 0;

                    for(int ind=i+1; ind<j; ind+=2) {
                        //left-true
                        long lt = dp[i][ind-1][1];
                        //left-false
                        long lf = dp[i][ind-1][0];
                        //right-true
                        long rt = dp[ind+1][j][1];
                        //right-false
                        long rf = dp[ind+1][j][0];

                        if(isTrue == 1) {
                            if( s.charAt(ind) == '&' ) {
                                count = ( count+(lt*rt) ) % MOD;
                            } else if ( s.charAt(ind) == '|' ) {
                                count = ( count+(lt*rt)+(lt*rf)+(lf*rt) ) % MOD;
                            } else {
                                count = ( count+(lt*rf)+(lf*rt) ) % MOD;
                            }
                        } else {
                            if( s.charAt(ind) == '&' ) {
                                count = ( count+(lt*rf)+(lf*rt)+(lf*rf) ) % MOD;
                            } else if ( s.charAt(ind) == '|' ) {
                                count = ( count+(lf*rf) ) % MOD;
                            } else {
                                count = ( count+(lt*rt)+(lf*rf) ) % MOD;
                            }
                        }

                    }

                    dp[i][j][isTrue] = (int) count;
                }
            }
        }

        return dp[0][l-1][1];
    }

    //space-reduction (not possible):
    //Left: dp[i][ind - 1] (same row i, earlier column)
    //Right: dp[ind + 1][j] (different rows for every split ind, not just i + 1)
}
