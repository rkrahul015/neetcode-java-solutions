class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";

        String s = "";
        for(int i =0; i<strs.size(); i++) {
            int len = strs.get(i).length();
            s +=len+"#"+strs.get(i);
        }
        System.out.println(s);
        return s;

    }

    public List<String> decode(String str) {
       if (str == "")  return new ArrayList<>();

       List<String> list = new ArrayList<>();
       
        int i =0;
        while(i < str.length()) {
            int j=i;

            while( str.charAt(i) != '#') {
                i++;
            }

            int len = Integer.parseInt(str.substring(j,i));
            i++;
            list.add(str.substring(i, i+len));

            i +=len;

        }


       System.out.println(list);
       return list;
    }
}
