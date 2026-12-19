class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, target, res, new ArrayList<>(), 0, 0);
        return res;
    }
    private void backtrack(int[] candidates, int target, List<List<Integer>> res, List<Integer> temp, int currSum, int idx) {
        if(currSum == target) {
            res.add(new ArrayList<>(temp));
            return;
        }

        if(idx == candidates.length || currSum > target) {
            return;
        }

        temp.add(candidates[idx]);
        backtrack(candidates, target, res, temp, currSum + candidates[idx], idx + 1);
        temp.remove(temp.size() - 1);
        while(idx+1 < candidates.length && candidates[idx] == candidates[idx+1]) {
            idx += 1;
        }
        backtrack(candidates, target, res, temp, currSum, idx + 1);
    }
}
