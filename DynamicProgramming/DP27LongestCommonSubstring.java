package DynamicProgramming;

public class DP27LongestCommonSubstring {
    // Can be obtained from previous LCS problem by just marking the
    // non-matching case as 0 (in substring
    // the non contiguous part should count to 0)
    // and the max length seen so far should be returned

    public int longCommSubstr(String s1, String s2) {
        int l1 = s1.length();
        int l2 = s2.length();

        int[] prev = new int[l2 + 1];

        int ans = 0;

        for (int ind1 = 1; ind1 <= l1; ind1++) {
            int[] curr = new int[l2 + 1];
            for (int ind2 = 1; ind2 <= l2; ind2++) {
                // match case
                if (s1.charAt(ind1 - 1) == s2.charAt(ind2 - 1)) {
                    curr[ind2] = 1 + prev[ind2 - 1];
                    ans = Math.max(ans, curr[ind2]);
                } else {
                    // not-match case
                    curr[ind2] = 0;
                }
            }

            prev = curr;
        }

        return ans;
    }
}
