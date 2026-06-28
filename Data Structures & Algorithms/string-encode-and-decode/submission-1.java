class Solution {

    public String encode(List<String> strs) {
        if(strs == null || strs.isEmpty()) return "";
        String str = strs.get(0);
        for(int i=1 ; i<strs.size(); i++) {
            str = str + "-" + strs.get(i);
        }
        return str+"-";
    }

    public List<String> decode(String str) {
        if(str == "") return new ArrayList<>();
        List<String> lst = new ArrayList<>();
        int n = str.length();
        int  start =0, end = 0;
        while(end < n) {
            if (str.charAt(end) == '-') {
                lst.add(str.substring(start,end));
                start = end+1;
            }
            end++;
        }
        return lst;
    }
}
