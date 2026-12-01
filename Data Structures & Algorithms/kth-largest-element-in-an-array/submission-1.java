class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();

        for (int num : nums) {
            maxHeap.offer(-1 * num);
        }
        System.out.println("built max heap: " + maxHeap + "\n");
        
        for (int i = 0; i < k - 1; i++) {
            maxHeap.poll();
            System.out.println(maxHeap);
        }

        return -1 * maxHeap.peek();
    }
}
