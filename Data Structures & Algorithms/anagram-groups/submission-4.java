class Solution {
    /*
    
    m : {
    sort： act {}
    pots {}
    
    
    
    }
    */
    public List<List<String>> groupAnagrams(String[] strs) {
          if(strs == null || strs.length ==0){
            return new ArrayList<>();
          }
          Map<String, List<String>> m = new HashMap<>();
          for(String s : strs){
            char[] temp = s.toCharArray();
            Arrays.sort(temp);
            String new_s = new String(temp);
            if(!m.containsKey(new_s)){
                m.put(new_s, new ArrayList<>());
            }
            m.get(new_s).add(s);
          }
          return new ArrayList<>(m.values());
}
}
