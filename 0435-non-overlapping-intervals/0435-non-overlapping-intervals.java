class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        if(arr.length == 0) return 0;

        Arrays.sort(arr, (a, b)-> a[1] - b[1]);

        int maxP = 1;
        int end = arr[0][1];

        for(int i=1; i<arr.length; i++){
            if(arr[i][0] >= end){
                maxP++;
                end = arr[i][1];
            }
        }

        return arr.length-maxP;
    }
}