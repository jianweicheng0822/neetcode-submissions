class Solution {
   /*
   
       xyyyxx

       r-l+1> maxFreq
       
          k=2
   */
    public int characterReplacement(String s, int k) {
        if(s == null || s.length() ==0){
            return 0;
        }

        Map<Character, Integer> m  = new HashMap<>();
        int maxFreq = 0;
        int ans = 0;
        int l =0;
        int r =0;
        while(r < s.length()){
            char c = s.charAt(r);
            m.put(c, m.getOrDefault(c,0) +1);
            maxFreq = Math.max(maxFreq, m.get(c));
            while(r-l+1 - maxFreq > k){
                char temp = s.charAt(l);
                 m.put(temp, m.get(temp)-1);
                 if(m.get(temp) == 0){
                    m.remove(temp);
                 }
                 l++;
            }
            ans = Math.max(ans, r-l+1);

            r++;
        }
        return ans;
    }
}
