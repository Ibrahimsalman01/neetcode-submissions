class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        Set<Integer> containerSet = new HashSet<>();
        while (l < r) {
            int container = Math.min(heights[l], heights[r]) * (r - l);
            containerSet.add(container);
            if (heights[l] < heights[r]) {
                l++;
            } else if (heights[l] > heights[r]) {
                r--;
            } else {
                l++;
                r--;
            }
        }
        return Collections.max(containerSet);
    }
}
