package DynamicProgramming;

import java.util.Arrays;

public class DP41LIS {
    //Recursion
    // public int lengthOfLIS(int[] nums) {
    //     return recursiveUtil( 0, -1, nums );
    // }

    // public int recursiveUtil(int i, int prevIndex, int[] nums) {
    //     if( i >= nums.length ) return 0;

    //     int take = 0;
    //     if( prevIndex==-1 || nums[i]>nums[prevIndex] ) take = 1 + recursiveUtil( i+1, i, nums );

    //     int notTake = recursiveUtil( i+1, prevIndex, nums );

    //     return Math.max( take, notTake );
    // }

    //Memoisation (index shifted prevIndex)
    // public int lengthOfLIS(int[] nums) {
    //     int l = nums.length;
    //     int[][] dp = new int[l][l+1];

    //     for( int[] arr: dp ) Arrays.fill(arr, -1);

    //     return recursiveUtil( 0, -1, nums, dp );
    // }

    // public int recursiveUtil(int i, int prevIndex, int[] nums, int[][] dp ) {
    //     if( i >= nums.length ) return 0;

    //     if( dp[i][prevIndex+1]!=-1 ) return dp[i][prevIndex+1];

    //     int take = 0;
    //     if( prevIndex==-1 || nums[i]>nums[prevIndex] ) take = 1 + recursiveUtil( i+1, i, nums, dp );

    //     int notTake = recursiveUtil( i+1, prevIndex, nums, dp );

    //     dp[i][prevIndex+1] = Math.max( take, notTake );
    //     return dp[i][prevIndex+1];
    // }

    //Tabulation (index shifted i)
    // public int lengthOfLIS(int[] nums) {
    //     int l = nums.length;
    //     int[][] dp = new int[l+1][l+1];

    //     for(int i=l-1; i>=0; i--) {
    //         for(int prevIndex=i-1; prevIndex>=-1; prevIndex--) {
    //             int take = 0;
    //             if( prevIndex==-1 || nums[i]>nums[prevIndex] ) take = 1 + dp[i+1][i+1];

    //             int notTake = dp[i+1][prevIndex+1];

    //             dp[i][prevIndex+1] = Math.max( take, notTake );
    //         }
    //     }

    //     return dp[0][0];
    // }

    //Space-reduction
    // public int lengthOfLIS(int[] nums) {
    //     int l = nums.length;
    //     int[] prev = new int[l+1];
    //     int[] curr = new int[l+1];

    //     for(int i=l-1; i>=0; i--) {
    //         for(int prevIndex=i-1; prevIndex>=-1; prevIndex--) {
    //             int take = 0;
    //             if( prevIndex==-1 || nums[i]>nums[prevIndex] ) take = 1 + prev[i+1];

    //             int notTake = prev[prevIndex+1];

    //             curr[prevIndex+1] = Math.max( take, notTake );
    //         }

    //         int[] temp = prev;
    //         prev = curr;
    //         curr = temp;
    //     }

    //     return prev[0];
    // }

    //Tabulation (just by thought not derived from recursion)
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int max = 1;

        Arrays.fill(dp, 1);

        for(int i=0; i<nums.length; i++) {
            for(int prevIndex=i-1; prevIndex>=0; prevIndex--) {
                if(nums[prevIndex] < nums[i]) {
                    dp[i] = Math.max( dp[prevIndex]+1, dp[i] );
                    max = Math.max( dp[i], max );
                }
            }
        }

        return max;
    }
}
