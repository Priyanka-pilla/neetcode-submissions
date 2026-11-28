class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded_string = new StringBuilder();
        for(String s: strs){
            encoded_string.append(s.length()).append('#').append(s);
        }
        return encoded_string.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded_strs = new ArrayList<>();
        int i=0;
        while(i<str.length()){
             int delimiterIndex = str.indexOf('#', i);
             int length = Integer.parseInt(str.substring(i, delimiterIndex));
             int start = delimiterIndex + 1;
            int end = start + length;
            decoded_strs.add(str.substring(start, end));
            i=end;
        }
    return decoded_strs;
    }
}