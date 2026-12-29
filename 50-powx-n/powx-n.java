class Solution {
    public double myPow(double x, int n) {
        long N=n;
        if(N<0){
            return 1/fun(x,-N);
        }
        return fun(x,N);
    }
    public static double fun(double x,double n){
        if(n==0){
            return 1;
        }
        if(n%2==1){
            return x*fun(x,n-1);
        }
        return fun(x*x ,n/2);
    }
}