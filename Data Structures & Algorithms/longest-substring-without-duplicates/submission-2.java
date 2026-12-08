class Solution {
    public int lengthOfLongestSubstring(String s) {
HashMap<Character, Integer> map = new HashMap<>();
        int left = 0, found = 0;

        for(int right = 0 ; right < s.length() ; right++){
            char c = s.charAt(right);
            left = Math.max(left , map.getOrDefault(c, -1)+1);
            map.put(c , right);
            found = Math.max(found, right - left +1);
        }

        return found;
        
    }
}