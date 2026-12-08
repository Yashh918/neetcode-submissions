class TrieNode {
    Map<Character, TrieNode> children;
    boolean isWord;
    String word;

    public TrieNode() {
        children = new HashMap<>();
        isWord = false;
        word = "";
    }

    public void addWord(String word) {
        TrieNode node = this;
        char[] arr = word.toCharArray();

        for (char c : arr) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }

        node.isWord = true;
        node.word = word;
    }
}

class Solution {
    private Set<String> ans;
    private int[][] visited;

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode node = new TrieNode();
        for (String word : words) {
            node.addWord(word);
        }

        int rows = board.length;
        int cols = board[0].length;
        
        ans = new HashSet<>();
        visited = new int[rows][cols];


        for (int r = 0; r < rows; ++r) {
            for (int c = 0; c < cols; ++c) {
                dfs(r, c, board, visited, node);
            }
        }

        return new ArrayList<>(ans);
    }

    public void dfs(int r, int c, char[][] board, int[][] visited, TrieNode node) {
        if(node.isWord){
            ans.add(node.word);
        }
        
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
            return;
        }
        if (visited[r][c] == 1 || !node.children.containsKey(board[r][c])) {
            return;
        }

        visited[r][c] = 1;
        node = node.children.get(board[r][c]);
        dfs(r+1, c, board, visited, node);
        dfs(r-1, c, board, visited, node);
        dfs(r, c+1, board, visited, node);
        dfs(r, c-1, board, visited, node);
        
        
        visited[r][c] = 0;
    }
}
