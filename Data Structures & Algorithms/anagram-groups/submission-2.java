class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> strMap = new HashMap<>();
        for (String s : strs) {
            char[] sChar = s.toCharArray();
            Arrays.sort(sChar);
            String sSorted = new String(sChar);

            strMap.putIfAbsent(sSorted, new ArrayList<>());
            strMap.get(sSorted).add(s);
        }
        return new ArrayList<>(strMap.values());
    }
}
