class WordDictionary {
    static class TrieNode {
        private Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }
    private TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root; // pointer
        for (char c : word.toCharArray()) {
            if (!cur.children.containsKey(c)) {
                cur.children.put(c, new TrieNode());
            }
            cur = cur.children.get(c);
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        // . to replace 26
        return dfs(root, 0, word.length(), word);
      
    }
    private boolean dfs(TrieNode cur, int index, int size, String word) {
        // Base case
        if (index == size) {
            return cur.isEnd;
        }
        char c = word.charAt(index);
        if(c == '.'){
            for(TrieNode n : cur.children.values()){
                boolean found = dfs(n, index + 1, size, word);
                if(found){
                    return true;
                }
            }
        }
        if(!cur.children.containsKey(c)){
            return false;
        }
        return dfs(cur.children.get(c), index+1, size, word);
    }

}

