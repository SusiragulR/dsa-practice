package DynamicProgramming;

public class DP51BurstBalloons {
    //recursion (learnt why to use a reverse flow (choosing the last balloon to be bursted in each set))

    // Why "last balloon burst" (reverse flow) instead of "first balloon burst":
    // - Popping a balloon FIRST deletes it and shifts neighbours, so [i, x-1] and [x+1, j]
    //   are NOT independent—each subproblem depends on what was popped outside it.
    // - Assuming x is popped LAST in [i, j] means [i, x-1] and [x+1, j] are already
    //   cleared before x bursts, so x's exact neighbours are always arr[i-1] and arr[j+1].
    // - That makes the subproblems independent and lets us combine:
    //     dp[i][x-1] + dp[x+1][j] + arr[i-1] * arr[x] * arr[j+1]


    // public int maxCoins(int[] nums) {
    //     int l = nums.length;

    //     int[] arr = new int[l+2];
    //     arr[0] = 1;
    //     arr[l+1] = 1;
    //     for(int ind=0; ind<l; ind++) arr[ind+1]=nums[ind];

    //     return recursiveUtil(1, l, arr);
    // }

    // public int recursiveUtil(int i, int j, int[] arr) {
    //     if(i > j) return 0;

    //     int max = Integer.MIN_VALUE;

    //     for(int ind=i; ind<=j; ind++) {
    //         int coins = arr[i-1] * arr[ind] * arr[j+1];

    //         max = Math.max( max , coins + recursiveUtil(i, ind-1, arr) + recursiveUtil(ind+1, j, arr) );
    //     }

    //     return max;
    // }

    //memoisation
    // public int maxCoins(int[] nums) {
    //     int l = nums.length;

    //     int[] arr = new int[l+2];
    //     arr[0] = 1;
    //     arr[l+1] = 1;
    //     for(int ind=0; ind<l; ind++) arr[ind+1]=nums[ind];

    //     int[][] dp = new int[l+2][l+2];
    //     for(int[] row: dp) Arrays.fill(row, -1);

    //     return recursiveUtil(1, l, arr, dp);
    // }

    // public int recursiveUtil(int i, int j, int[] arr, int[][] dp) {
    //     if(i > j) return 0;

    //     if(dp[i][j] != -1) return dp[i][j];

    //     int max = Integer.MIN_VALUE;

    //     for(int ind=i; ind<=j; ind++) {
    //         int coins = arr[i-1] * arr[ind] * arr[j+1];

    //         max = Math.max( max , coins + recursiveUtil(i, ind-1, arr, dp) + recursiveUtil(ind+1, j, arr, dp) );
    //     }

    //     return dp[i][j] = max;
    // }

    //tabulation
    public int maxCoins(int[] nums) {
        int l = nums.length;

        int[] arr = new int[l+2];
        arr[0] = 1;
        arr[l+1] = 1;
        for(int ind=0; ind<l; ind++) arr[ind+1]=nums[ind];

        int[][] dp = new int[l+2][l+2];

        //no need of base case (if(i > j) return 0;) as those values are already initialised to 0

        for(int i=l; i>=1; i--) {
            for(int j=i; j<=l; j++) {
                int max = Integer.MIN_VALUE;

                for(int ind=i; ind<=j; ind++) {
                    int coins = arr[i-1] * arr[ind] * arr[j+1];

                    max = Math.max( max , coins + dp[i][ind-1] + dp[ind+1][j] );
                }

                dp[i][j] = max;
            }
        }

        return dp[1][l];
    }
}
