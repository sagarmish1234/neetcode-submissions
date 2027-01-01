class Solution {
    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";
        String[] list = new String[strs.size()];
        for (int i = 0; i < strs.size(); i++) {
            list[i] = encodeString(strs.get(i));
        }
        return "#" + strs.stream().map(str -> encodeString(str)).collect(Collectors.joining("-"));
        
    }

    private String encodeString(String str) {
        int[] list = new int[str.length()];
        for (int i = 0; i < str.length(); i++) {
            list[i] = (int) str.charAt(i);
        }
        return Arrays.stream(list).mapToObj(String::valueOf).collect(Collectors.joining("|"));
    }

    public List<String> decode(String str) {
        if (str.isEmpty()) return new LinkedList<>();
        String[] list = str.substring(1).split("-", -1);
        List<String> ans = new LinkedList<>();
        for (String s : list) {
            ans.add(decodeString(s));
        }
        return ans;
    }

    private String decodeString(String str) {
        if (str.isEmpty()) return "";
        String[] list = str.split("\\|");
        StringBuilder ans = new StringBuilder();
        for (String s : list) {
            ans.append((char) Integer.parseInt(s));
        }
        return ans.toString();
    }
}