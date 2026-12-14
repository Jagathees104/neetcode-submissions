class Solution {

          public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder("");
        String delimeter ="#";
        for(String str: strs){
            int count = str.length();
            encoded.append(count);
            encoded.append(delimeter);
            encoded.append(str);
        }
        return encoded.toString();
        }

      public static List<String> decode(String str) {
               String delimeter = "#";
               List<String> decoded = new ArrayList();
               int i = 0;
               while (i < str.length()) {
                   int delimiterIndex = str.indexOf("#", i);
                   int count = Integer.parseInt(str.substring(i, delimiterIndex));
                   int end = delimiterIndex + count+1;
                   decoded.add(str.substring(delimiterIndex + 1, end));
                   i = end;
               }
               return decoded;
           }
}
