package DynamicProgramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DP45LongestStringChain {
    public int longestStrChain(String[] words) {
        Arrays.sort( words, (a, b) -> b.length() - a.length() );

        int[] dp = new int[words.length];
        int maxLen = 1;

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            dp[i] = 1;
        }

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j <= i-1; j++) {

                if ( isPossible(words[i], words[j]) && dp[j]+1>dp[i] ) {
                    dp[i] = dp[j]+1;
                    maxLen = Math.max( maxLen, dp[i] );
                }

            }
        }

        // System.out.println( Arrays.toString(dp) );
        // System.out.println( maxLen );

        return maxLen;
    }

    public boolean isPossible (String s1, String s2) {
        if(s1.length()+1 != s2.length()) return false;

        int first=0, second=0;
        while( second<s2.length() && first<s1.length() ) {
            if( s1.charAt(first) == s2.charAt(second) ) {
                first++;
                second++;
            }
            else second++;
        }

        //System.out.println(s1+" , "+s2+" -> "+"("+first+","+second+") -> "+ ( first==s1.length()-1 && ( second==s2.length()-1 || second==s2.length() )) );

        return ( first==s1.length() && second==s2.length() ) ||
                ( first==s1.length() && second==s2.length()-1 );
    }
}
