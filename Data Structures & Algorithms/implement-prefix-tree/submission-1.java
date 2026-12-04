class PrefixTree {
    boolean end;
    Map<Character, PrefixTree> map;

    public PrefixTree() {
        end = false;
        map = new HashMap<>();
    }

    public void insert(String word) {
        PrefixTree node = this;
        char[] arr = word.toCharArray();
        
        for(char ch : arr){
            if(!node.map.containsKey(ch)){
                node.map.put(ch, new PrefixTree());
            }
            
            node = node.map.get(ch);
        }

        node.end = true;
    }

    public boolean search(String word) {
        PrefixTree node = this;
        char[] arr = word.toCharArray();

        for(char ch : arr){
            if(!node.map.containsKey(ch)){
                return false;
            }

            node = node.map.get(ch);
        }

        return node.end;
    }

    public boolean startsWith(String prefix) {
        PrefixTree node = this;
        char[] arr = prefix.toCharArray();

        for(char ch : arr){
            if(!node.map.containsKey(ch)){
                return false;
            }

            node = node.map.get(ch);
        }

        return true;
    }
}
