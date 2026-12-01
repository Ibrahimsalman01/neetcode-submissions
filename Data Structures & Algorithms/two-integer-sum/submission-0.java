class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> diffMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];
            if (!diffMap.containsKey(difference)) {
                diffMap.put(nums[i], i);
            } else {
                return new int[]{diffMap.get(difference), i};
            }
        }
        return new int[]{-1};
    }
}
