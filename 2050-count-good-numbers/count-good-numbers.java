class Solution {
    static final int MOD = 1_000_000_007;
    public int countGoodNumbers(long n) {
        return (int)((power(5,(n+1)/2)*1L*power(4,n/2))%MOD);
    }
    public long power(long x,long p)
    {
        long ans=1;
        while(p>0)
        {
            if(p%2==1)
            ans=(ans*x)%MOD;

            x=(x*x)%MOD;
            p=p/2;
        }
        return ans;
    }
}