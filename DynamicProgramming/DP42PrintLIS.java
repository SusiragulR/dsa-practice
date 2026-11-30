package DynamicProgramming;

import java.util.ArrayList;
import java.util.Collections;

public class DP42PrintLIS {
    public ArrayList<Integer> getLIS(int nums[]) {
        int[] dp = new int[nums.length];
        int[] hash = new int[nums.length];
        int maxLen = 1;
        int maxLenIndex = 0;

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
            hash[i] = i;
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j <= i-1; j++) {

                if ( nums[j]<nums[i] && dp[j]+1>dp[i] ) {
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

        Collections.reverse( ans );
        return ans;
    }
}
