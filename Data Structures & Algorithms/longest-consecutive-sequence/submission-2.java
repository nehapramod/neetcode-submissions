class Solution {
    public int longestConsecutive(int[] nums) {
        // Put every number in a set so checking for a neighbor takes O(1)
        Set<Integer> set = new HashSet<>();
        for(int n: nums){
            set.add(n);
        }

        int longest = 0;
        // Loop over the set rather than the array so duplicates are skipped
        for(int n: set){
            // Only start counting if n is the first number of a run
            if(set.contains(n-1)) continue;
            
            int len = 1;
            // Count upward while the next number is in the set
            while(set.contains(n+len)){
                len++;
            }
            longest = Math.max(len, longest);
        }
        return longest;
    }
}
