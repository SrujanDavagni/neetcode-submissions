class Solution {
    public boolean helper(char[][] board, String word, boolean[][] vis, int i, int j, int index){
        if(index == word.length()) return true;
        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length || vis[i][j] || word.charAt(index) != board[i][j]) return false;

        vis[i][j] = true;
        if (helper(board, word, vis, i + 1, j, index + 1) || 
            helper(board, word, vis, i - 1, j, index + 1) ||
            helper(board, word, vis, i, j + 1, index + 1) ||
            helper(board, word, vis, i, j - 1, index + 1))
            {
                return true;
            }
        vis[i][j] = false;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == word.charAt(0)){
                    if(helper(board, word, vis, i, j, 0)) return true;
                }
            }
        }
        return false;
    }
}
