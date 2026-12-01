class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);

        int longestSequence = 0;
        for (int i = 0; i < nums.length; i++) {
            int count = 1;
            int num = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] - num == 1) {
                    count++;
                    num = nums[j];
                }
            }
            if (count > longestSequence) {
                longestSequence = count;
            }
        }
        return longestSequence;
    }
}
