class Solution {

    public String encode(List<String> strs) {
        String string = String.join(",", strs);
        decode(string);
        return string;
        }

    public List<String> decode(String str) {
        List<String> list = Arrays.asList(str.split(",",-1));
        return list;
    }
}
