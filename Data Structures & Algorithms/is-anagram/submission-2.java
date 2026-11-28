class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> string1 = new HashMap<>();
        Map<Character, Integer> string2 = new HashMap<>();
        if(s.length()!=t.length())
            return false;
        for(char c: s.toCharArray()){
            string1.put(c, string1.getOrDefault(c, 0)+1);
        }
        for(char c: t.toCharArray()){
            string2.put(c, string2.getOrDefault(c, 0)+1);
        }
        return string1.equals(string2);
    }
}

