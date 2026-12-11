import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // prefMatch[i]: earliest index in t where s[0..i-1] finishes matching; m if impossible
        int[] prefMatch = new int[n + 1];
        Arrays.fill(prefMatch, m);
        prefMatch[0] = -1;

        int p = 0;
        for (int i = 0; i < n; i++) {
            char target = s.charAt(i);
            while (p < m && t.charAt(p) != target) {
                p++;
            }
            if (p < m) {
                prefMatch[i + 1] = p;
                p++;
            } else {
                break;
            }
        }

        // Already a subsequence without any replacement
        if (prefMatch[n] < m) {
            return true;
        }

        // suffMatch[j]: latest index in t where s[j..n-1] starts matching; -1 if impossible
        int[] suffMatch = new int[n + 1];
        Arrays.fill(suffMatch, -1);
        suffMatch[n] = m;

        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char target = s.charAt(i);
            while (q >= 0 && t.charAt(q) != target) {
                q--;
            }
            if (q >= 0) {
                suffMatch[i] = q;
                q--;
            } else {
                break;
            }
        }

        for (int k = 0; k < n; k++) {
            int left = prefMatch[k];
            int right = suffMatch[k + 1];
            if (left < m && right >= 0 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}