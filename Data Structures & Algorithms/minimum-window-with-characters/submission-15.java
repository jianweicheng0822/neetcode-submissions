class Solution {
    /*
    Slindg window tenique:

          Shrink the window
     r -  expand the window until we find all valid characters

    duplicates fine

    Terminal condition:

    valid - substring of s such that every character in t

    s1 map ->
    s2 map ->

    */
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() == 0 || t.length() == 0) {
            return "";
        }
        Map<Character, Integer> s_h = new HashMap<>();
        Map<Character, Integer> t_h = new HashMap<>();
        int valid = 0;
        int l = 0;
        int r = 0;
        int minLength = Integer.MAX_VALUE;
        int start = 0;
        for (char c : t.toCharArray()) {
            t_h.put(c, t_h.getOrDefault(c, 0) + 1);
        }

        while (r < s.length()) {
            char rc = s.charAt(r);
            s_h.put(rc, s_h.getOrDefault(rc, 0) + 1);
            if (t_h.containsKey(rc) && t_h.get(rc).equals(s_h.get(rc))) {
                valid++;
            }
            while (valid == t_h.size()) {
                if( r - l + 1 < minLength){
                    minLength = r-l+1;
                    start = l;
                }
                

                char lc = s.charAt(l);
                s_h.put(lc, s_h.get(lc) - 1);

                if (t_h.containsKey(lc) && s_h.get(lc) < t_h.get(lc)) {
                    valid--;
                }
                if (s_h.get(lc) == 0) {
                    s_h.remove(lc); // code cleanness
                }
                l++;
            }

            r++;
        }
        if(minLength == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minLength);
    }
}
