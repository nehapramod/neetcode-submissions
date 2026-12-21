class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] T = new int[nums.length];
        Arrays.fill(T,1);
        for(int i=1; i<nums.length; i++){
            for(int j=0; j<i; j++){
                if(nums[i] > nums[j]){
                    T[i] = Math.max(T[i],T[j]+1);
                }
            }
        }
        int max = T[0];
        for(int i=1; i<nums.length; i++){
            max = Math.max(max, T[i]);
        }
        return max;
    }
}
