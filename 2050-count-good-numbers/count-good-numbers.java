class Solution {
    public int countGoodNumbers(long n) {
        long mod=1_000_000_007L;
        long even=(n+1)/2;
        long odd =n/2;
        long even_poi=func(5,even,mod);
        long odd_poi=func(4,odd,mod);
        return (int)((even_poi*odd_poi)%mod);     
    }
    public static long func(long x,long n,long mod){
        if(n==0){
            return 1;
        }
        if(n%2==1){
            return (x * func(x,n-1,mod))%mod;
        }
        return func(((x*x)%mod),n/2,mod);
    }
}