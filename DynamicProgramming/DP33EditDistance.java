package DynamicProgramming;

public class DP33EditDistance {
    //Recursion
    // public int minDistance(String s1, String s2) {
    //     return recursiveUtil( s1.length()-1, s2.length()-1, s1, s2 );
    // }

    // public int recursiveUtil(int i, int j, String s1, String s2) {
    //     //base
    //     if( i<0 ) return j+1;
    //     if( j<0 ) return i+1;

    //     //recursive
    //     if( s1.charAt(i) == s2.charAt(j) ) return recursiveUtil( i-1, j-1, s1, s2 );

    //     int insert = 1 + recursiveUtil( i, j-1, s1, s2 );
    //     int delete = 1 + recursiveUtil( i-1, j, s1, s2 );
    //     int replace = 1 + recursiveUtil( i-1, j-1, s1, s2 );

    //     return Math.min( insert, Math.min( delete, replace ) );
    // }

    //Memoisation
    // public int minDistance(String s1, String s2) {
    //     int l1 = s1.length();
    //     int l2 = s2.length();

    //     int[][] dp = new int[l1][l2];

    //     for(int[] arr: dp) Arrays.fill(arr, -1);

    //     return recursiveUtil( s1.length()-1, s2.length()-1, s1, s2, dp );
    // }

    // public int recursiveUtil(int i, int j, String s1, String s2, int[][] dp) {
    //     //base
    //     if( i<0 ) return j+1;
    //     if( j<0 ) return i+1;

    //     if(dp[i][j] != -1) return dp[i][j];

    //     //recursive
    //     if( s1.charAt(i) == s2.charAt(j) ) return recursiveUtil( i-1, j-1, s1, s2, dp );

    //     int insert = 1 + recursiveUtil( i, j-1, s1, s2, dp );
    //     int delete = 1 + recursiveUtil( i-1, j, s1, s2, dp );
    //     int replace = 1 + recursiveUtil( i-1, j-1, s1, s2, dp );

    //     dp[i][j] = Math.min( insert, Math.min( delete, replace ) );
    //     return dp[i][j];
    // }

    //Tabulation (indx shifted)
    // public int minDistance(String s1, String s2) {
    //     int l1 = s1.length();
    //     int l2 = s2.length();

    //     int[][] dp = new int[l1+1][l2+1];

    //  // MAIN TWEAK TO NOTE:
    //  // In recursion:
    //  // i < 0 (0 chars left in s1) returns j + 1 (count of 0-indexed chars 0..j left in s2).
    //  // j < 0 (0 chars left in s2) returns i + 1 (count of 0-indexed chars 0..i left in s1).
    //  //
    //  // In index-shifted dp[l1 + 1][l2 + 1], index 0 already represents length 0 (empty prefix):
    //  // dp[i][0] -> s1 has i chars, s2 is empty -> needs 'i' deletions (not i + 1).
    //  // dp[0][j] -> s1 is empty, s2 has j chars -> needs 'j' insertions (not j + 1).
    //  // Using i + 1 / j + 1 makes dp[0][0] = 1 instead of 0 ("" to "" needs 0 operations).

    //     for(int i=0; i<=l1; i++) dp[i][0] = i;
    //     for(int j=0; j<=l2; j++) dp[0][j] = j;

    //     for(int i=1; i<=l1; i++) {
    //         for(int j=1; j<=l2; j++) {
    //             if( s1.charAt(i-1) == s2.charAt(j-1) ) dp[i][j] =  dp[i-1][j-1];
    //             else {
    //                 int insert = 1 + dp[i][j-1];
    //                 int delete = 1 + dp[i-1][j];
    //                 int replace = 1 + dp[i-1][j-1];

    //                 dp[i][j] = Math.min( insert, Math.min( delete, replace ) );
    //             }
    //         }
    //     }

    //     return dp[l1][l2];
    // }

    //Space-reduction
    public int minDistance(String s1, String s2) {
        int l1 = s1.length();
        int l2 = s2.length();

        int[] prev = new int[l2+1];

        for(int j=0; j<=l2; j++) prev[j] = j;

        for(int i=1; i<=l1; i++) {
            int[] curr = new int[l2+1];
            curr[0] = i;

            for(int j=1; j<=l2; j++) {
                if( s1.charAt(i-1) == s2.charAt(j-1) ) curr[j] =  prev[j-1];
                else {
                    int insert = 1 + curr[j-1];
                    int delete = 1 + prev[j];
                    int replace = 1 + prev[j-1];

                    curr[j] = Math.min( insert, Math.min( delete, replace ) );
                }
            }

            prev = curr;
        }

        return prev[l2];
    }
}
