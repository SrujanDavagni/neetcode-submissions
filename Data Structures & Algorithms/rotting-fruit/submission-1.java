class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1) fresh++;
                if(grid[i][j] == 2) {
                    q.offer(new int[]{i, j});
                }
            }
        }

        int[][] directions = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        while(fresh > 0 && !q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                int[] cur = q.poll();
                int r = cur[0];
                int c = cur[1];
                for(int[] dir : directions){
                    int newR = r + dir[0];
                    int newC = c + dir[1];
                    if(newR >= 0 && newR < n && newC >= 0 && newC < m && grid[newR][newC] == 1){
                        grid[newR][newC] = 2;
                        q.offer(new int[]{newR, newC});
                        fresh--;
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
}
