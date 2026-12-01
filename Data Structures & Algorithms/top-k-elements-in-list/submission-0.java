class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            seen.put(nums[i], seen.getOrDefault(nums[i], 0) + 1);
        }
        
        List<Integer> keys = new ArrayList<>(seen.keySet());
        List<Integer> values = new ArrayList<>(seen.values());
        System.out.println("keys " + keys);
        System.out.println("values " + values);
        int[] result = new int[k];
        
        for (int i = 0; i < k; i++) {
            int maxVal = values.get(0);
            int maxInd = 0;
            for (int j = 0; j < values.size(); j++) {
                if (values.get(j) > maxVal) {
                    maxVal = values.get(j);
                    maxInd = j;
                }
            }
            System.out.println("maxVal = " + maxVal);
            System.out.println("maxInd = " + maxInd);

            result[i] = keys.get(maxInd);
            System.out.println(result);
            
            values.set(maxInd, 0);
        }

        return result;
    }
}
