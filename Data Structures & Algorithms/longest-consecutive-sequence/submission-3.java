class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        int ans = 0;
        for(int num: nums){
            System.out.println(num);
            if(set.contains(num-1))
                continue;
            int count = 0;
            int current = num;
            while(set.contains(current)){
                set.remove(current);
                current++;
                count++;
            }
            ans = Math.max(ans,count);
        }
        return ans;
    }

}