class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            int wLen = word.length();
            if (idx + wLen > n || !s.startsWith(word, idx)) {
                return false;
            }
            idx += wLen;
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}