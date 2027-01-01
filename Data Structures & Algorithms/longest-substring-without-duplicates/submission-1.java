class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 0)
            return 0;
        int i = 0;
        int j = 0;
        int ans = 0;
        int[] map = new int[256];
        while (j < s.length()) {
            map[s.charAt(j)]++;
            while (i < j && map[s.charAt(j)] > 1) {
                map[s.charAt(i++)]--;
            }
            ans = Math.max(ans, j - i + 1);
            j++;
        }

        return ans;
    }
}