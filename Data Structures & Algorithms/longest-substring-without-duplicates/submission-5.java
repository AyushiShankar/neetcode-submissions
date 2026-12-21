class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxLength = Integer.MIN_VALUE;
        HashMap<Character, Integer> map = new HashMap<>();
        if(s.length()==0) return 0;

        while (right < s.length()) {
            char ch = s.charAt(right);
            int previous = map.getOrDefault(ch, -1);
            if(previous >= left){
                map.remove(ch);
                left = previous+1;
            }
            map.put(ch, right);
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;
    }
}
