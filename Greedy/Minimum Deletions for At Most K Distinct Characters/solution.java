class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] counts = new int[distinct];
        int j = 0;

        for (int f : freq) {
            if (f > 0) {
                counts[j++] = f;
            }
        }

        java.util.Arrays.sort(counts);

        int ans = 0;
        for (int i = 0; i < distinct - k; i++) {
            ans += counts[i];
        }

        return ans;
    }
}