class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> strMap = new HashMap<>();

        for (String str : strs) {
            int[] count = new int[26];

            for (char c : str.toCharArray()) {
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            strMap.putIfAbsent(key, new ArrayList<>());
            strMap.get(key).add(str);
        }
        return new ArrayList<>(strMap.values());
    }
}
