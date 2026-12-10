class Solution {
    public int func(int i,int s,int tar,int c[],int dp[][]){
        if(s==tar)return 1;
        if(i==c.length||s>tar)return 0;
        if(dp[i][s]!=-1)return dp[i][s];
        int t=0;
        if(s<=tar-c[i]){
            t=func(i,s+c[i],tar,c,dp);
        }
        int nt=func(i+1,s,tar,c,dp);
        return dp[i][s]=t+nt;
    }
    public int change(int amount, int[] coins) {
      int dp[][]=new int[coins.length][amount+1];
      for(int i=0;i<coins.length;i++){
        Arrays.fill(dp[i],-1);
      }
        return func(0,0,amount,coins,dp);
    }
}