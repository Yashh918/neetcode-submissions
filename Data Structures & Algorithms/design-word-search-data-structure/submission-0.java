class WordDictionary {
    Map<Character, WordDictionary> map;
    boolean end;

    public WordDictionary() {
        map = new HashMap<>();
        end = false;
    }

    public void addWord(String word) {
        WordDictionary node = this;
        char[] arr = word.toCharArray();

        for (char ch : arr) {
            if (!node.map.containsKey(ch)) {
                node.map.put(ch, new WordDictionary());
            }

            node = node.map.get(ch);
        }

        node.end = true;
    }

    public boolean search(String word) {
        WordDictionary node = this;
        return dfs(word, 0, node);
    }

    public boolean dfs(String word, int index, WordDictionary node) {
        if (word.length() == index) {
            return node.end;
        }
        
        char curr = word.charAt(index);
        if (curr != '.') {
            if (!node.map.containsKey(curr)) {
                return false;
            }
            return dfs(word, index + 1, node.map.get(curr));
        }

        if (curr == '.') {
            for (WordDictionary child : node.map.values()) {
                if(dfs(word, index + 1, child)){
                    return true;
                }
            }
        }

        return false;
    }
}
