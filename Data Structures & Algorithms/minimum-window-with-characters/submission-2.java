class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }
        int i = 0;
        int j = 0;
        int[] smap = new int[256];
        int[] tmap = new int[256];
        for (int k = 0; k < t.length(); k++) {
            tmap[t.charAt(k)]++;
        }
        int start = -1;
        int len = s.length()+1;
        while (j < s.length()) {
            smap[s.charAt(j)]++;

            while (valid(smap, tmap)) {
                if (len > (j - i + 1)) {
                    start = i;
                    len = j - i + 1;
                }
                smap[s.charAt(i)]--;
                i++;
            }
            j++;
        }
        if(start==-1)
        return "";
        return s.substring(start, start + len);
    }
    private boolean valid(int[] smap, int[] tmap) {
        for (int i = 0; i < 256; i++) {
            if (tmap[i] > smap[i])
                return false;
        }

        return true;
    }
}
