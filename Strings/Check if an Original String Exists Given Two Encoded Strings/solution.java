
import java.util.*;

class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();

        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = diff + 1000;

        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean result = false;

        // Parse numbers from s1
        int num = 0;
        for (int p = i; p < n && Character.isDigit(s1.charAt(p)); p++) {
            num = num * 10 + (s1.charAt(p) - '0');

            if (dfs(p + 1, j, diff + num)) {
                result = true;
                break;
            }
        }

        // Parse numbers from s2
        num = 0;
        if (!result) {
            for (int p = j; p < m && Character.isDigit(s2.charAt(p)); p++) {
                num = num * 10 + (s2.charAt(p) - '0');

                if (dfs(i, p + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // Match letters when possible
        if (!result && diff > 0 && j < m &&
                Character.isLetter(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }

        if (!result && diff < 0 && i < n &&
                Character.isLetter(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }

        if (!result && diff == 0 && i < n && j < m &&
                Character.isLetter(s1.charAt(i)) &&
                Character.isLetter(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {
            result = dfs(i + 1, j + 1, 0);
        }

        memo[i][j][offset] = result;
        return result;
    }
}
