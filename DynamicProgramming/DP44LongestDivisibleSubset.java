package DynamicProgramming;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class DP44LongestDivisibleSubset {

    //Important thing to note: SUBSET
    //SUBSET need not to be sequential

    public List<Integer> largestDivisibleSubset(int[] nums) {
        int[] dp = new int[nums.length];
        int[] hash = new int[nums.length];
        int maxLen = 1;
        int maxLenIndex = 0;

        Arrays.sort( nums );

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
            hash[i] = i;
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j <= i-1; j++) {

                if ( nums[i]%nums[j]==0 && dp[j]+1>dp[i] ) {
                    dp[i] = dp[j]+1;
                    hash[i] = j;
                }

            }

            if( dp[i] > maxLen ) {
                maxLen = dp[i];
                maxLenIndex = i;
            }
        }

        // System.out.println( Arrays.toString(dp) );
        // System.out.println( Arrays.toString(hash) );
        // System.out.println( maxLenIndex );

        int ind = maxLenIndex;

        while( hash[ind] != ind ) {
            ans.add(nums[ind]);
            ind = hash[ind];
        }
        ans.add( nums[ind] );

        return ans;
    }
}
