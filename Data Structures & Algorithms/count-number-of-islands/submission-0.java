class Solution {
    private int[][] dirs = {{-1,0}, {1,0}, {0,1}, {0,-1}};
    public int numIslands(char[][] grid) {
        if(grid == null || grid.length == 0) return 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int n=0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] == '1' && visited[r][c] == false){
                    bfs(grid, visited, r, c);
                    n++;
                }
            }
        }
        return n;
    }

    private void bfs(char[][] grid, boolean[][] visited, int r, int c){
        int rows = grid.length, cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        visited[r][c] = true;
        queue.offer(new int[]{r,c});

        while(!queue.isEmpty()){
            int[] cell = queue.poll();
            for(int[] d : dirs){
                int row = cell[0]+d[0];
                int col = cell[1]+d[1];
                if(row >= 0 && row<rows && col>=0 && col<cols && grid[row][col] == '1' && visited[row][col] == false){
                    queue.offer(new int[]{row,col});
                    visited[row][col] = true;
                }
            } 

        }
    }
}
