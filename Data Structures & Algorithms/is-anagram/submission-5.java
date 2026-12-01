class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (!sMap.containsKey(s.charAt(i))) sMap.put(s.charAt(i), 1);
            if (!tMap.containsKey(t.charAt(i))) tMap.put(t.charAt(i), 1);

            sMap.replace(s.charAt(i), sMap.get(s.charAt(i)) + 1);
            tMap.replace(t.charAt(i), tMap.get(t.charAt(i)) + 1);
        }
        return sMap.equals(tMap);
    }
}
