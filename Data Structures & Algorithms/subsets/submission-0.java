class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        findSubsets(nums, res, new ArrayList<>(), 0);
        return res;
    }
    private void findSubsets(int[] nums, List<List<Integer>> res, List<Integer> temp, int idx) {
        if(idx == nums.length) {
            res.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        findSubsets(nums, res, temp, idx+1);
        temp.remove(temp.size()-1);
        findSubsets(nums, res, temp, idx+1);
    }
}
