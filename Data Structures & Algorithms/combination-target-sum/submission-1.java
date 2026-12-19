class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        util(nums, res, target, new ArrayList<>(), 0, 0);
        return res;
    }
    private void util(int[] nums, List<List<Integer>> res, int target, List<Integer> temp, int currSum, int idx) {
        if(currSum == target) {
            res.add(new ArrayList<>(temp));
            return;
        }
        if(idx >= nums.length || currSum > target) {
            return;
        }
        temp.add(nums[idx]);
        util(nums, res, target, temp, currSum + nums[idx], idx);
        temp.remove(temp.size() - 1);
        util(nums, res, target, temp, currSum, idx+1);

    }
}
