class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 0)
            return 0;
        int i = 0;
        int j = 0;
        int ans = 0;
        boolean[] map = new boolean[256];
        while (j < s.length()) {
            while (map[s.charAt(j)]){
                map[s.charAt(i++)] = false;
            }
            map[s.charAt(j)] = true;
            ans = Math.max(ans,j-i+1);
            j++;
        }

        return ans;
    }
}