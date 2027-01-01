class Solution {
    public int characterReplacement(String s, int k) {
        int i =0;
        int j =0;
        int ans = 0;
        int[] map = new int[256];
        int maxFreq = 0;
        while(j< s.length()){
            map[s.charAt(j)]++;
            if(map[s.charAt(j)]>maxFreq){
                maxFreq = map[s.charAt(j)];
            }
            if((maxFreq+k)<(j-i+1)){
                map[s.charAt(i)]--;
                i++;
            }
            ans = Math.max(ans,j-i+1);
            j++;
        }
        return ans;
    }
}
