class Solution {
    private List<Integer> subset;
    private List<List<Integer>> res;

    public List<List<Integer>> subsets(int[] nums) {
        res = new ArrayList<>();
        subset = new ArrayList<>();
        dfs(0, nums);
        return res;
    }

    private void dfs(int i, int[] nums){
        if(i>=nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[i]);
        dfs(i+1,nums);
        subset.remove(subset.size() - 1);
        dfs(i+1,nums);
    }
}
