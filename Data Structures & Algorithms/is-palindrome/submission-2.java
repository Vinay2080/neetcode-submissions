class Solution {
    public boolean isPalindrome(String s) {
        int i = 0; 
        int j = s.length() - 1;
       while(i <= j){
        char first = s.charAt(i);
        char last = s.charAt(j);
        if(!isAlphanumeric(first)){
            j--;
            continue;
        }
        if(!isAlphanumeric(last)){
            i++;
            continue;
        }
        if(Character.toLowerCase(first) != Character.toLowerCase(last)){
            return false;
        }
        i++;
        j--;
       } 
       return true;
    }

    boolean isAlphanumeric(char ch){
        return (ch >= 'a' && ch <= 'z' ||
        ch >= 'A' && ch <= 'Z' ||
        ch >= '0' && ch <= '9');
    }
}
