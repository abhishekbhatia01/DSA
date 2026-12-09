class Solution {
    public int maxProfit(int[] arr) {
        int minP = arr[0];
        int maxP = 0;
        
        for(int n : arr){
            minP = Math.min(minP, n);
            int p = n - minP;
            
            maxP = Math.max(maxP, p);
        }
        
        return maxP;
    }
}