class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        int m = o.length;
        int n = o[0].length;

        if(o[0][0] == 1) return 0;

        int dp[][] = new int[m][n];
        dp[0][0] = 1;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(o[i][j] == 1){
                    dp[i][j] = 0;
                }
                else{
                    if(i==0 && j==0){
                        continue;
                    }

                    int up = (i>0) ? dp[i-1][j] : 0;
                    int right = (j>0) ? dp[i][j-1] : 0;

                    dp[i][j] = up+right;
                }
            }
        }

        return dp[m-1][n-1];
    }
}