class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =0;
        int maxLength = 0;
        Map<Character, Integer> map = new HashMap<>();
       for(int i = 0; i< s.length(); i++){
        int right = i;
        char c = s.charAt(i);
        if(map.containsKey(c)){
        int lastSeenIndex = map.getOrDefault(c, -1);
        left = Math.max(left, lastSeenIndex);
        }
        int length = right - left;
        if(length > maxLength){
            maxLength = length;
        }
         map.put(c, i);
       }
       return maxLength;  
    }
}
