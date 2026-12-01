class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        Arrays.fill(result, 1);
        
        for (int i = 0; i < nums.length; i++) {
            int j = 0;
            while (j < nums.length) {
                if (j == i) {
                    j++;
                    continue;
                } else {
                    result[i] *= nums[j];
                    j++;
                }
            }
        }
        return result;
    }
}  
