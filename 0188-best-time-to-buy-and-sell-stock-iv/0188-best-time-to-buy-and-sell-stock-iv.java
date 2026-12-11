class Solution {
    public int maxProfit(int k, int[] p) {
        int n=p.length;
        int dp[][][]=new int[n+1][2][k+1];

        for(int i=n-1;i>=0;i--){
            for(int b=0;b<=1;b++){
                for(int c=1;c<=k;c++){
                    if(b==1){
                        dp[i][b][c]=Math.max(-p[i]+dp[i+1][0][c],dp[i+1][1][c]);
                    }
                    else dp[i][b][c]=Math.max(p[i]+dp[i+1][1][c-1],dp[i+1][0][c]);
                }
            }
        }
    return dp[0][1][k];
    }
}