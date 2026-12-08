class Solution {
    /*
    
    s1 s2

    s2 permutaion of s1
    

    "abc"

    "lecabee"
          
    

    
    
    */
    public boolean checkInclusion(String s1, String s2) {
        if(s1 == null || s2 == null || s1.length()  == 0 || s2.length() ==0){
            return false;
        }
        HashMap<Character, Integer> hs1 = new HashMap<>();
        for(int i =0; i < s1.length(); i++){
            char c = s1.charAt(i);
             hs1.put(c, hs1.getOrDefault(c,0) +1);
        }
        HashMap<Character, Integer> hs2 = new HashMap<>();
        int l =0;
        int r =0;
        while(r < s2.length()){
            char c = s2.charAt(r);
            hs2.put(c, hs2.getOrDefault(c, 0) +1);
            if(r - l + 1 > s1.length()){
                char left = s2.charAt(l);
                hs2.put(left, hs2.get(left) -1);
                if(hs2.get(left) ==0){
                    hs2.remove(left);
                }
                l++;
            }
            if(hs1.equals(hs2)){
                return true;
            }
            r++;
        }
        return false;

    }
}
