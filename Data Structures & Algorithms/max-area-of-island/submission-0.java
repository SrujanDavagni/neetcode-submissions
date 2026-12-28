class Solution {
    private int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    private int dfs(int[][] grid, int n, int m, int row, int col){
        if(row < 0 || row >= n || col < 0 || col >= m || grid[row][col] == 0){
            return 0;
        }
        grid[row][col] = 0;
        int area = 1;
        for(int[] dir : directions){
            area = area + dfs(grid, n, m, row + dir[0], col + dir[1]);
        }
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int area = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1){
                    area = Math.max(area, dfs(grid, n, m, i, j));
                }
            }
        }
        return area;
    }
}