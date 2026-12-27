package DynamicProgramming;

import java.util.Arrays;

public class DP50MinCostToCutAStick {
    //normal recursion
    // public int minCost(int n, int[] cuts) {
    //     Arrays.sort(cuts);
    //     return recursiveUtil(0, n, cuts);
    // }


    // public int recursiveUtil(int i, int j, int[] cuts) {
    //     if(i == j) return 0;

    //     int min = (int) 1e9;
    //     boolean hasCut = false;

    //     for(int cut: cuts) {
    //         if(cut>i && cut<j) {
    //             hasCut = true;
    //             int cost = (j-i) + recursiveUtil(i,cut,cuts) + recursiveUtil(cut,j,cuts);
    //             min = Math.min( min, cost );
    //         }
    //     }

    //     return hasCut ? min : 0;
    // }

    //padding front and back with 0 and n
    // public int minCost(int n, int[] cuts) {
    //     Arrays.sort(cuts);

    //     int[] arr = new int[cuts.length+2];
    //     arr[0] = 0;
    //     for(int i=0; i<cuts.length; i++) arr[i+1] = cuts[i];
    //     arr[cuts.length+1] = n;

    //     return recursiveUtil(1, cuts.length, arr);
    // }

    // public int recursiveUtil(int i, int j, int[] arr) {
    //     if(i>j) return 0;

    //     int min = (int) 1e9;

    //     for(int x=i; x<=j; x++) {
    //         int cost = ( arr[j+1]-arr[i-1] ) + recursiveUtil(i,x-1,arr) + recursiveUtil(x+1,j,arr);
    //         min = Math.min( min, cost );
    //     }

    //     return min;
    // }

    //meoization
    // public int minCost(int n, int[] cuts) {
    //     Arrays.sort(cuts);

    //     int l = cuts.length;

    //     int[] arr = new int[l+2];
    //     arr[0] = 0;
    //     for(int i=0; i<l; i++) arr[i+1] = cuts[i];
    //     arr[l+1] = n;

    //     int[][] dp = new int[l+2][l+2];
    //     for(int[] row: dp) Arrays.fill( row, -1 );

    //     return recursiveUtil(1, l, arr, dp);
    // }

    // public int recursiveUtil(int i, int j, int[] arr, int[][] dp) {
    //     if(i>j) return 0;

    //     if(dp[i][j] != -1) return dp[i][j];

    //     int min = (int) 1e9;

    //     for(int x=i; x<=j; x++) {
    //         int cost = ( arr[j+1]-arr[i-1] ) + recursiveUtil(i,x-1,arr,dp) + recursiveUtil(x+1,j,arr,dp);
    //         min = Math.min( min, cost );
    //     }

    //     return dp[i][j] = min;
    // }

    //tabulation
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);

        int l = cuts.length;

        int[] arr = new int[l+2];
        arr[0] = 0;
        for(int i=0; i<l; i++) arr[i+1] = cuts[i];
        arr[l+1] = n;

        int[][] dp = new int[l+2][l+2];

        //base case (if(i>j) return 0;) is already handled as all elements are initialised to 0

        for(int i=l; i>=1; i--) {
            for(int j=i; j<=l; j++) {
                int min = (int) 1e9;

                for(int x=i; x<=j; x++) {
                    int cost = ( arr[j+1]-arr[i-1] ) + dp[i][x-1] + dp[x+1][j];
                    min = Math.min( min, cost );
                }

                dp[i][j] = min;
            }
        }

        return dp[1][l];
    }
}
