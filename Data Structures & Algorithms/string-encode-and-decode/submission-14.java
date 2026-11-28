class Solution {
/*
This question is about using the stringbuilder to split the strings, and add up to a whole string.
win, lost, happy, mad
*/
    public String encode(List<String> strs) {
       if(strs == null || strs.isEmpty()){
        return "";
       }
       StringBuilder sb = new StringBuilder();
       for(String s : strs){
        sb.append(s.length());
        sb.append("#");
        sb.append(s);
       } 
       return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> output = new ArrayList<>();
        //2#ha3#sad
        int l  =0;
        int r  =0;
        while(r < str.length()){    
            while(str.charAt(r) != '#' ){
                r++;
            }
            int temp = Integer.parseInt(str.substring(l, r));
      
            l =  r+1;
            r =  l + temp;
            String s = str.substring(l, r);
            output.add(s);
            l = r;
        }
        return output;
    }
}
