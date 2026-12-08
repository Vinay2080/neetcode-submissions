class Solution {
    public boolean isValid(String s) {
        if(s.length() == 0 || s.isEmpty()){
            return true;
        }
        Deque<Character> deque = new ArrayDeque<>();
        for(int i = 0; i< s.length(); i++){
            char c = s.charAt(i);
            if(c == '(' || c == '[' || c == '{'){
                deque.push(c);
            }else{
                deque.pop();
            }
        }
        return deque.isEmpty();
    }
}
