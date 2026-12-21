class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean end = false;
}
class WordDictionary {
    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for(char c: word.toCharArray()){
            int i = c-'a';
            if(cur.children[i] == null){
                cur.children[i] = new TrieNode();
            }
            cur = cur.children[i];
        }
        cur.end = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int j, TrieNode node){
        TrieNode cur = node;
        for(int i=j; i<word.length(); i++){
            char c = word.charAt(i);
            if(c == '.'){
                for(TrieNode child: cur.children){
                    if(child!=null && dfs(word, i+1, child)) return true;
                }
                return false;
            } else{
                if(cur.children[c-'a'] == null) return false;
                cur = cur.children[c-'a'];
            }
        }
        return cur.end;
    }
}
