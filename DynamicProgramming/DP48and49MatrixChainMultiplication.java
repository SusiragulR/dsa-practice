package DynamicProgramming;

public class DP48and49MatrixChainMultiplication {
    //Recursion
    // static int matrixMultiplication(int arr[]) {
    //     return recursiveUtil( 1, arr.length-1, arr );
    // }

    // static int recursiveUtil( int i, int j, int[] arr ) {
    //     if( i==j ) return 0;

    //     int min = (int) 1e9;

    //     for(int k=i; k<=j-1; k++) {
    //         min = Math.min(
    //                 min ,
    //                 arr[i-1]*arr[k]*arr[j] +
    //                 recursiveUtil( i, k, arr ) +
    //                 recursiveUtil( k+1, j, arr )
    //             );
    //     }

    //     return min;
    // }

    //Memoisation
    // static int matrixMultiplication(int arr[]) {
    //     int[][] dp = new int[arr.length][arr.length];

    //     for(int[] array: dp) Arrays.fill( array, -1 );

    //     return recursiveUtil( 1, arr.length-1, arr, dp );
    // }

    // static int recursiveUtil( int i, int j, int[] arr, int[][] dp ) {
    //     if( i==j ) return 0;

    //     if( dp[i][j] != -1 ) return dp[i][j];

    //     int min = (int) 1e9;

    //     for(int k=i; k<=j-1; k++) {
    //         min = Math.min(
    //             min ,
    //             arr[i-1]*arr[k]*arr[j] + recursiveUtil( i, k, arr, dp ) + recursiveUtil( k+1, j, arr, dp )
    //         );
    //     }

    //     dp[i][j] = min;

    //     return dp[i][j];
    // }

    //Tabulation
    static int matrixMultiplication(int arr[]) {
        int l = arr.length;
        int[][] dp = new int[l][l];

        //base case if if(i==j) it should be 0. It's already initialised with Os in java

        for(int i=l-1; i>=1; i--) {
            for(int j=i+1; j<=l-1; j++) {
                int min = (int) 1e9;

                for(int k=i; k<=j-1; k++) {
                    min = Math.min(
                            min ,
                            arr[i-1]*arr[k]*arr[j] + dp[i][k] + dp[k+1][j]
                    );
                }

                dp[i][j] = min;
            }
        }

        return dp[1][l-1];
    }
}
