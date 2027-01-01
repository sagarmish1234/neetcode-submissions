class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        int ans = 0;
        for(int num : nums){
            if(set.contains(num-1)){
                continue;
            }
            int start = num;
            while(set.contains(start)){
                start++;
            }
            ans = Math.max(ans,start - num);
        }

        return ans;
        
    }
}
