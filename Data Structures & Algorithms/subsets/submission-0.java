class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subList = new ArrayList<>();
        findNode(nums, 0, subList, res);
        return res;
    }

    public void findNode(int[] nums, int index, List<Integer> subList, List<List<Integer>> resList) {
        if (index >= nums.length) {
            resList.add(new ArrayList<>(subList));
            return;
        }

        // add the newest node
        subList.add(nums[index]);
        findNode(nums, index + 1, subList, resList);

        // remove the newest node
        subList.remove(subList.size() -  1);
        findNode(nums, index + 1, subList, resList);
    }
    
}
