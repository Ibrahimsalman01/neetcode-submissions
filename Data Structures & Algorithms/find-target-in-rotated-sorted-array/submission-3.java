class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            int m = l + (r - l) / 2;
            if (nums[m] > nums[r]) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        
        int p = l;
        System.out.println(p);

        int result = binarySearch(nums, target, 0, p - 1);
        if (result != -1) {
            return result;
        }
        return binarySearch(nums, target, p, nums.length - 1);
    }

    public int binarySearch(int[] n, int target, int l, int r) {
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (n[m] == target) {
                return m;
            } else if (n[m] > target) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return -1;
    }
}
