

class Solution {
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

        // Build target frequency map
        for (char c : t.toCharArray()) {
            t_h.put(c, t_h.getOrDefault(c, 0) + 1);
        }

        // Expand the sliding window
        while (r < s.length()) {
            char rc = s.charAt(r);
            s_h.put(rc, s_h.getOrDefault(rc, 0) + 1);

            // A character reaches its required frequency
            if (t_h.containsKey(rc) && s_h.get(rc).equals(t_h.get(rc))) {
                valid++;
            }

            // Shrink the window while it is valid
            while (valid == t_h.size()) {

                // Update the minimum window
                if (r - l + 1 < minLength) {
                    minLength = r - l + 1;
                    start = l;
                }

                char lc = s.charAt(l);
                s_h.put(lc, s_h.get(lc) - 1);

                // A character falls below its required frequency
                if (t_h.containsKey(lc) && s_h.get(lc) < t_h.get(lc)) {
                    valid--;
                }

                if (s_h.get(lc) == 0) {
                    s_h.remove(lc);
                }

                l++;
            }

            r++;
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}
