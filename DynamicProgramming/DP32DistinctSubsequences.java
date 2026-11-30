package DynamicProgramming;

public class DP32DistinctSubsequences {
    //Recursion
    // public int numDistinct(String s, String t) {
    //     return recursiveUtil( s.length()-1, t.length()-1, s, t);
    // }

    // public int recursiveUtil( int indS, int indT, String s, String t ) {
    //     if(indS<0) return (indT>=0) ? 0 : 1;
    //     if(indT<0) return 1;

    //     int take = 0;
    //     //if there's a match, take value could change
    //     if( s.charAt(indS)==t.charAt(indT) ) take = recursiveUtil( indS-1, indT-1, s, t);
    //     int notTake = recursiveUtil( indS-1, indT, s, t);

    //     return take + notTake;
    // }

    //Memoisation
    // public int numDistinct(String s, String t) {
    //     int l1 = s.length();
    //     int l2 = t.length();

    //     int[][] dp = new int[l1][l2];

    //     for(int[] arr: dp) Arrays.fill(arr, -1);

    //     return recursiveUtil( s.length()-1, t.length()-1, s, t, dp);
    // }

    // public int recursiveUtil( int indS, int indT, String s, String t, int[][] dp ) {
    //     if(indS<0) return (indT>=0) ? 0 : 1;
    //     if(indT<0) return 1;

    //     if(dp[indS][indT] != -1) return dp[indS][indT];

    //     int take = 0;
    //     //if there's a match, take value could change
    //     if( s.charAt(indS)==t.charAt(indT) ) take = recursiveUtil( indS-1, indT-1, s, t, dp);
    //     int notTake = recursiveUtil( indS-1, indT, s, t, dp);

    //     dp[indS][indT] = take + notTake;
    //     return dp[indS][indT];
    // }

    //Index-shifted tabulation
    // public int numDistinct(String s, String t) {
    //     int l1 = s.length();
    //     int l2 = t.length();

    //     int[][] dp = new int[l1+1][l2+1];

    //     for(int i=0; i<=l1; i++) dp[i][0]=1;

    //     for(int indS=1; indS<=l1; indS++) {
    //         for(int indT=1; indT<=l2; indT++) {
    //             int take = 0;
    //             //if there's a match, take value could change
    //             if( s.charAt(indS-1)==t.charAt(indT-1) ) take = dp[indS-1][indT-1];
    //             int notTake = dp[indS-1][indT];

    //             dp[indS][indT] = take + notTake;
    //         }
    //     }

    //     return dp[l1][l2];
    // }

    //Space-reduction
    public int numDistinct(String s, String t) {
        int l1 = s.length();
        int l2 = t.length();

        int[] prev = new int[l2+1];

        prev[0]=1;

        for(int indS=1; indS<=l1; indS++) {
            for(int indT=l2; indT>=1; indT--) {
                int take = 0;
                //if there's a match, take value could change
                if( s.charAt(indS-1)==t.charAt(indT-1) ) take = prev[indT-1];
                int notTake = prev[indT];

                prev[indT] = take + notTake;
            }
        }

        return prev[l2];
    }
}
