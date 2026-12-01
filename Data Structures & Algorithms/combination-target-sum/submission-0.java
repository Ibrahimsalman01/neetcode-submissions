class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        findSum(nums, res, subset, 0, target);
        return res;
    }

    public void findSum(int[] nums, List<List<Integer>> res, List<Integer> subset, int index, int target) {
        if (target == 0) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if (index >= nums.length || target < 0) {
            return;
        }

        // first decision is to add the same value
        subset.add(nums[index]);
        findSum(nums, res, subset, index, target - nums[index]);
        // second decision is to NOT add the same value
        subset.remove(subset.size() - 1);
        findSum(nums, res, subset, index + 1, target);
    }
}
