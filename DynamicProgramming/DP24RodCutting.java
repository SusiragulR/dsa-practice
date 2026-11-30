package DynamicProgramming;

public class DP24RodCutting {
    //Recursion
    // public int cutRod(int[] price) {
    //     return recursiveUtil( price.length-1, price.length, price );
    // }

    // public int recursiveUtil (int ind, int target, int[] price) {
    //     if(ind == 0) {
    //         //for index=0, rod length is 1
    //         return target * price[0];
    //     }

    //     // rod-length = ind+1
    //     int take = Integer.MIN_VALUE;
    //     if(target >= ind+1) take = price[ind] + recursiveUtil( ind, target-(ind+1), price );

    //     int notTake = recursiveUtil( ind-1, target, price );

    //     return Math.max( take, notTake );
    // }

    //Memoisation
    // public int cutRod(int[] price) {
    //     int[][] dp = new int[price.length][price.length+1];

    //     return recursiveUtil( price.length-1, price.length, price, dp );
    // }

    // public int recursiveUtil (int ind, int target, int[] price, int[][] dp) {
    //     if(ind == 0) {
    //         //for index=0, rod length is 1
    //         return target * price[0];
    //     }

    //     if(dp[ind][target] != 0) return dp[ind][target];

    //     // rod-length = ind+1
    //     int take = Integer.MIN_VALUE;
    //     if(target >= ind+1) take = price[ind] + recursiveUtil( ind, target-(ind+1), price, dp );

    //     int notTake = recursiveUtil( ind-1, target, price, dp );

    //     dp[ind][target] = Math.max( take, notTake );
    //     return dp[ind][target];
    // }

    //Tabulation
    // public int cutRod(int[] price) {
    //     int[][] dp = new int[price.length][price.length+1];

    //     for(int target=0; target<price.length+1; target++) {
    //         dp[0][target] = target * price[0];
    //     }

    //     for(int ind=1; ind<price.length; ind++) {
    //         for(int target=0; target<price.length+1; target++) {
    //             // rod-length = ind+1
    //             int take = Integer.MIN_VALUE;
    //             if(target >= ind+1) take = price[ind] + dp[ind][target-(ind+1)];

    //             int notTake = dp[ind-1][target];

    //             dp[ind][target] = Math.max( take, notTake );
    //         }
    //     }

    //     return dp[price.length-1][price.length];
    // }

    //Space-reduction
    public int cutRod(int[] price) {
        int[] prevRow = new int[price.length+1];

        for(int target=0; target<price.length+1; target++) {
            prevRow[target] = target * price[0];
        }

        for(int ind=1; ind<price.length; ind++) {
            for(int target=0; target<price.length+1; target++) {
                // rod-length = ind+1
                int take = Integer.MIN_VALUE;
                if(target >= ind+1) take = price[ind] + prevRow[target-(ind+1)];

                int notTake = prevRow[target];

                prevRow[target] = Math.max( take, notTake );
            }
        }

        return prevRow[price.length];
    }
}
