class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n: nums){
            set.add(n);
        }

        int longest = 0;
        for(int n: set){
            int len = 0;
            if(set.contains(n-1)){
                continue;
            } else {
                len++;
                while(set.contains(n+len)){
                    len++;
                }
            }
            longest = Math.max(len, longest);
        }
        return longest;
    }
}
