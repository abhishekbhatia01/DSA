class Solution {
    public int solve(int i, int n[], int dp[]){
        if(i == 0) return n[0];
        if(i<0) return 0;

        if(dp[i] != -1) return dp[i];

        int rob = n[i] + solve(i-2, n, dp);
        int skip = solve(i-1, n, dp);

        return dp[i] = Math.max(rob, skip);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int n1[] = new int[n-1];
        int n2[] = new int[n-1];

        for(int i=0; i<n; i++){
            if(i != 0){
                n1[i-1] = nums[i];
            }
            if(i != n-1){
                n2[i] = nums[i];
            }
        }

        int[] dp1 = new int[n-1];
        int[] dp2 = new int[n-1];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int max1 = solve(n-2, n1, dp1);
        int max2 = solve(n-2, n2, dp2);

        return Math.max(max1, max2);
    }
}