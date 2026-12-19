class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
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
        while(idx+1 < nums.length && nums[idx] == nums[idx+1]) {
            idx += 1;
        }
        findSubsets(nums, res, temp, idx+1);
    }
}
