class Solution {
    private int[][] direction = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private void dfs(char[][] grid, int n, int m, int row, int col){
        if(row < 0 || row >= n || col < 0 || col >= m || grid[row][col] == '0'){
            return;
        }
        grid[row][col] = '0';
        for(int[] dir : direction){
            dfs(grid, n, m, row + dir[0], col + dir[1]);
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int islands = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == '1'){
                    dfs(grid, n, m, i, j);
                    islands++;
                }
            }
        }
        return islands;
    }
}