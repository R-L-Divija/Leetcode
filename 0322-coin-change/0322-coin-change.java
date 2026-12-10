class Solution {
    public int func(int i,int s,int c[],int tar,int dp[][]){
        if(s==tar)return 0;
        if(s>tar||i==c.length)return Integer.MAX_VALUE;
        if(dp[i][s]!=-1)return dp[i][s];
        int t=Integer.MAX_VALUE;
        if(s<=t-c[i]){
            if(func(i,s+c[i],c,tar,dp)!=Integer.MAX_VALUE){
            t=1+func(i,s+c[i],c,tar,dp);
            }
        }
        int nt=func(i+1,s,c,tar,dp);

        return dp[i][s]=Math.min(t,nt);

    }
    public int coinChange(int[] coins, int amount) {
        if(amount==0)return 0;
        int dp[][]=new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(0,0,coins,amount,dp)==Integer.MAX_VALUE?-1:func(0,0,coins,amount,dp);
    }
}