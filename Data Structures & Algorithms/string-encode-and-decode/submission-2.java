class Solution {

    StringBuilder sb = new StringBuilder();

    public String encode(List<String> strs) {
        for(String s: strs){
            sb.append(s.length()).append('#').append(s);
        }
        String string = sb.toString();
        decode(string);
        return string;
        }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            int length = Integer.parseInt(str.substring(i, j));
            j++;

            list.add(str.substring(j, j+length));
            i = j + length;
            
        }
        return list;
    }
}
