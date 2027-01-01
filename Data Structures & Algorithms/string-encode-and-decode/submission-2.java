class Solution {
    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String str : strs) {
            builder.append(str.length());
            builder.append("#");
            builder.append(str);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        List<String> ans = new LinkedList<>();
        while (i < str.length()) {
            StringBuilder num = new StringBuilder();
            while (str.charAt(i) != '#') {
                num.append(str.charAt(i++));
            }
            int length = Integer.parseInt(num.toString());
            i++;
            ans.add(str.substring(i, i + length));
            i = i + length;
        }
        return ans;
    }
}
