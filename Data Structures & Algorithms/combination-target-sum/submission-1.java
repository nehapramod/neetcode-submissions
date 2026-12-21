class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(0, new ArrayList<>(), 0, nums, target, res);
        return res;
    }

    private void dfs(int i, List<Integer> curr, int sum, int[] nums, int target, List<List<Integer>> res){
        if(sum == target){
            res.add(new ArrayList<>(curr));
            return;
        }

        if(sum > target || i>=nums.length) return;

        curr.add(nums[i]);
        dfs(i, curr, sum+nums[i], nums, target, res);

        curr.remove(curr.size()-1);
        dfs(i+1, curr, sum, nums, target, res);
    }
}
