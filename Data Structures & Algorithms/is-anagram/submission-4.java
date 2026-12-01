class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        for (int i = 0; i < sChars.length; i++) {
            if (!sMap.containsKey(sChars[i])) sMap.put(sChars[i], 1);
            if (!tMap.containsKey(tChars[i])) tMap.put(tChars[i], 1);

            sMap.replace(sChars[i], sMap.get(sChars[i]) + 1);
            tMap.replace(tChars[i], tMap.get(tChars[i]) + 1);
        }
        return sMap.equals(tMap);
    }
}
