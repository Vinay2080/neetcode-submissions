class Solution {
    public boolean isValid(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('[',']');
        map.put('{', '}');
        for(int i = 0; i< s.length(); i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                deque.push(c);
            }else{
                if(deque.isEmpty() || map.get(deque.peek()) != c){
                    return false;
                }
                deque.pop();
            }
        }
        return deque.isEmpty();
    }
}
