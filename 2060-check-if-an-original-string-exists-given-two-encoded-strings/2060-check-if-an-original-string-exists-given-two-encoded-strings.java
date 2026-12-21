import java.util.HashSet;
import java.util.Set;

class Solution {
    private String s1;
    private String s2;
    private int n1;
    private int n2;
    private Set<Long> failed;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.failed = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        long key = (((long) i * 45L + j) * 2005L) + (diff + 1002L);
        if (failed.contains(key)) {
            return false;
        }

        boolean ans = false;

        if (diff > 0) {
            if (j < n2) {
                char c = s2.charAt(j);
                if (Character.isDigit(c)) {
                    int val = 0;
                    for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                        val = val * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - val)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(i, j + 1, diff - 1);
                }
            }
        } else if (diff < 0) {
            if (i < n1) {
                char c = s1.charAt(i);
                if (Character.isDigit(c)) {
                    int val = 0;
                    for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                        val = val * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + val)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(i + 1, j, diff + 1);
                }
            }
        } else {
            if (i < n1 && Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, val)) {
                        ans = true;
                        break;
                    }
                }
            } else if (j < n2 && Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, -val)) {
                        ans = true;
                        break;
                    }
                }
            } else if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        if (!ans) {
            failed.add(key);
        }
        return ans;
    }
}