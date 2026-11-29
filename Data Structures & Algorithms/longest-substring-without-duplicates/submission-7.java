class Solution {
    public int lengthOfLongestSubstring(String s) {
        //Sliding window
        //Shrink window and expand window by pointers
        if(s == null || s.length() ==0){
            return 0;
        }
        int l =0;
        int r =0;
        Map<Character,Integer> m = new HashMap<>();
        int max  = Integer.MIN_VALUE;
        while(r < s.length()){
            char c = s.charAt(r);
            while(m.containsKey(c)){
                char temp = s.charAt(l);
                m.put(temp, m.get(temp)-1);
                if(m.get(temp) == 0){
                    m.remove(temp);
                }
                l++;
            }
            m.put(c, m.getOrDefault(c,0) +1);
            max = Math.max(max, r-l + 1);
            r++;
        }
        return max;
    }
}
