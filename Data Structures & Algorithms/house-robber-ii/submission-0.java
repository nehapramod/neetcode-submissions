class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(dp(Arrays.copyOfRange(nums,0,nums.length-1)), dp(Arrays.copyOfRange(nums,1,nums.length)));
    }

    private int dp(int[] nums){
        if(nums.length ==0) return 0;
        if(nums.length == 1) return nums[0];
        int[] t = new int[nums.length];

        t[0] = nums[0];
        t[1] = Math.max(nums[0],nums[1]);
        for(int i=2; i<nums.length; i++){
            t[i] = Math.max(t[i-1], t[i-2]+nums[i]);
        }
        return t[nums.length-1];
    }
}
