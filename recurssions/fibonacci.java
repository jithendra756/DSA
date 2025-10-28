package recurssions;

public class fibonacci {
    public static int method(int n,int dp[]){
        if(n==0 || n==1)
        {
            return n;
        }
        else if(dp[n]>0){
            return dp[n];
        }
        return dp[n]=method(n-1,dp)+method(n-2,dp);
    }
}
