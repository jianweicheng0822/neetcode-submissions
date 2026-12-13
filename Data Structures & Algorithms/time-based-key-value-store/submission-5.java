
class TimeMap {

    class Pair {
        String v;
        int t;

        Pair(String v, int t) {
            this.v = v;
            this.t = t;
        }
    }

    private HashMap<String, List<Pair>> m;

    public TimeMap() {
        m = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        if (!m.containsKey(key)) {
            m.put(key, new ArrayList<>());
        }

        m.get(key).add(new Pair(value, timestamp));
    }

    public String get(String key, int timestamp) {

        List<Pair> p = m.get(key);

        if (p == null) {
            return "";
        }

        int l = 0;
        int r = p.size() - 1;

        String res = "";

        while (l <= r) {

            int mid = l + (r - l) / 2;

            if (p.get(mid).t <= timestamp) {

                res = p.get(mid).v;

                // 符合条件，继续往右找更大的 timestamp
                l = mid + 1;

            } else {

                // timestamp 太大，往左找
                r = mid - 1;
            }
        }

        return res;
    }
}
