class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0 || s.isEmpty()){
            return 0;
        }
        int left =0;
        int maxLength = 0;
        Map<Character, Integer> map = new HashMap<>();
       for(int i = 0; i< s.length(); i++){
        int right = i;
        char c = s.charAt(i);
        if(map.containsKey(c)){
        int lastSeenIndex = map.getOrDefault(c, -1);
        left = Math.max(left, lastSeenIndex + 1);
        }
        int length = right - left+ 1;
        if(length > maxLength){
            maxLength = length;
        }
         map.put(c, i);
       }
       return maxLength;  
    }
}
