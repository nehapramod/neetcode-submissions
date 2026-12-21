class Solution {
    private boolean[][] path;
    public boolean exist(char[][] board, String word) {
        path = new boolean[board.length][board[0].length];
        for(int r = 0; r<board.length; r++){
            for(int c = 0; c<board[0].length; c++){
                if(dfs(board, word, r,c,0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int i){
        if(i == word.length()) return true;

        if(c<0 || r <0 || c>=board[0].length || r>=board.length || path[r][c] || word.charAt(i) != board[r][c]) return false;

        path[r][c] = true;

        boolean res = dfs(board, word, r+1, c,i+1)|| dfs(board, word, r-1, c,i+1) || dfs(board, word,r,c+1,i+1) || dfs(board, word,r, c-1,i+1);

        path[r][c] = false;

        return res;
    }
}
