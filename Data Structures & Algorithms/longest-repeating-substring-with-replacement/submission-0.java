class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> freq = new HashMap<>();
            int count = 0;
            for (int j = i; j < s.length(); j++) {
                freq.put(s.charAt(j), freq.getOrDefault(s.charAt(j), 0) + 1);
                count = Math.max(count, freq.get(s.charAt(j)));
                if ((j - i + 1) - count <= k) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }
        return max;
    }
}
