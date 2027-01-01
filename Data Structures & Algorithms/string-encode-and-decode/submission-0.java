class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded=new StringBuilder();
        for(int i=0;i<strs.size();i++){
            String string=strs.get(i);
            encoded.append(string.length());
            encoded.append('#');
            encoded.append(string);
        }
        return encoded.toString();
    }

   public List<String> decode(String str) {

    List<String> list = new ArrayList<>();
    int i = 0;

    while (i < str.length()) {

        int j = str.indexOf('#', i);

        int size = Integer.parseInt(str.substring(i, j));

        String strr = str.substring(j + 1, j + 1 + size);

        list.add(strr);

        i = j + 1 + size;
    }

    return list;
}
}