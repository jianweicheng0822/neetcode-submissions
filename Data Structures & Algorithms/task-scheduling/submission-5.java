class Solution {
    /*
    
    X X Y Y  n =2 
    Math.max(tasks.length, (maxFreq - 1) * (n + 1) + maxCharacters)
    
    */
    public int leastInterval(char[] tasks, int n) {
        if(tasks == null || tasks.length ==0  || n < 0){
            return 0;
        }
        int maxFreq = 0;
        int maxChar = 0;
        Map<Character,Integer> map = new HashMap<>();
        for(char c : tasks){
            map.put(c, map.getOrDefault(c,0) +1);
            maxFreq = Math.max(maxFreq, map.get(c));
        }
        for(int v : map.values()){
            if(v == maxFreq){
                maxChar++;
            }
        }
        return Math.max(tasks.length, (maxFreq -1) * (n+1) + maxChar);

    }
}
