import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long curAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            curAppeal += i - lastPos[ch];
            lastPos[ch] = i;
            totalAppeal += curAppeal;
        }

        return totalAppeal;
    }
}