class Solution {
    public double myPow(double x, int n) {
        if(n == 1) return x;
        if(n == 0) return 1;

        double pow = myPow(x, n/2);

        if(n%2 == 0){
            return pow * pow;
        } 
        else{
            return pow*pow*(n<0?1/x:x);
        }
    }
}