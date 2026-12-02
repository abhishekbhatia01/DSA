class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] time = new int[m][n];

        for(int i=0; i<m; i++){
            Arrays.fill(time[i], Integer.MIN_VALUE);
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 2){
                    dfs(grid, i, j, time, 0);
                }
            }
        }

        int totalTime = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1 && time[i][j] == Integer.MIN_VALUE){
                    return -1;
                }
                else{
                    totalTime = Math.max(totalTime, time[i][j]);
                }
            }
        }

        return totalTime;
    }

    public void dfs(int[][] grid, int i, int j, int[][] time, int currTime){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length ||grid[i][j] == 0){
            return;
        }

        if(time[i][j] != Integer.MIN_VALUE && time[i][j] <= currTime){
            return;
        }

        time[i][j] = currTime;

        dfs(grid, i-1, j, time, currTime+1);
        dfs(grid, i+1, j, time, currTime+1);
        dfs(grid, i, j-1, time, currTime+1);
        dfs(grid, i, j+1, time, currTime+1);
    }
}