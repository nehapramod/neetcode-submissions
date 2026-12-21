class Solution {
    private static int[][] dirs = {{-1,0},{1,0},{0,1},{0,-1}};
    public int orangesRotting(int[][] grid) {
        int fresh = 0, rows = grid.length, cols = grid[0].length, level = 0;
        Deque<int[]> q = new ArrayDeque<>();
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == 1) fresh++;
                else if(grid[i][j] == 2) q.offer(new int[]{i,j});
            }
        }

        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            for(int i=0; i<size; i++){
                int[] val = q.poll();
                int row = val[0];
                int col = val[1];
                for(int[] d: dirs){
                    int nr = row + d[0];
                    int nc = col + d[1];
                    if(nr >=0 && nc>=0 && nr < rows && nc < cols && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[]{nr,nc});
                    }
                }   
            }
            level++;
        }

        if(fresh == 0){
            return level;
        }
        return -1;
    }
}
