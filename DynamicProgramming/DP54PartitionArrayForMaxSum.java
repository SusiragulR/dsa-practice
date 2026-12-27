package DynamicProgramming;

public class DP54PartitionArrayForMaxSum {
    //recursion
    // public int maxSumAfterPartitioning(int[] arr, int k) {
    //     return recursiveUtil( 0, k, arr );
    // }

    // public int recursiveUtil(int i, int k, int[] arr) {
    //     if(i == arr.length) return 0;

    //     int maxSoFar = Integer.MIN_VALUE;

    //     int ans = Integer.MIN_VALUE;

    //     for(int j=i; j<Math.min(arr.length, i+k); j++) {
    //         maxSoFar = Math.max( maxSoFar, arr[j] );

    //         int sum = ( (j-i+1)*maxSoFar ) + recursiveUtil( j+1, k, arr );

    //         ans = Math.max( ans, sum );
    //     }

    //     return ans;
    // }

    //memoisation
    // public int maxSumAfterPartitioning(int[] arr, int k) {
    //     int[] dp = new int[arr.length];
    //     Arrays.fill( dp, -1 );

    //     return recursiveUtil( 0, k, arr, dp );
    // }

    // public int recursiveUtil(int i, int k, int[] arr, int[] dp) {
    //     if(i == arr.length) return 0;

    //     if( dp[i] != -1 ) return dp[i];

    //     int maxSoFar = Integer.MIN_VALUE;

    //     int ans = Integer.MIN_VALUE;

    //     for(int j=i; j<Math.min(arr.length, i+k); j++) {
    //         maxSoFar = Math.max( maxSoFar, arr[j] );

    //         int sum = ( (j-i+1)*maxSoFar ) + recursiveUtil( j+1, k, arr, dp );

    //         ans = Math.max( ans, sum );
    //     }

    //     return dp[i] = ans;
    // }

    //tabulation
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length + 1];

        for(int i=arr.length-1; i>=0; i--) {
            int maxSoFar = Integer.MIN_VALUE;

            int ans = Integer.MIN_VALUE;

            for(int j=i; j<Math.min(arr.length, i+k); j++) {
                maxSoFar = Math.max( maxSoFar, arr[j] );

                int sum = ( (j-i+1)*maxSoFar ) + dp[j+1];

                ans = Math.max( ans, sum );
            }

            dp[i] = ans;
        }

        return dp[0];
    }
}
