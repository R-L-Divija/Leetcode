class Solution {
    public int func(int i,int s,int c[],int tar,int dp[][]){
        if(s==tar)return 0;
        if(i>=c.length)return Integer.MAX_VALUE;
        int t=Integer.MAX_VALUE;
        if(dp[i][s]!=-1)return dp[i][s];
        if(s<=tar-c[i]){
            int ans=func(i,s+c[i],c,tar,dp);
            if(ans!=Integer.MAX_VALUE){
            t=1+ans;}
        }
        int nt=func(i+1,s,c,tar,dp);
        return dp[i][s]=Math.min(t,nt);
    }
    public int coinChange(int[] c, int t) {
        if(t==0)return 0;
       
        int dp[][]=new int[c.length][t+1];
        for(int i=0;i<c.length;i++){
            Arrays.fill(dp[i],-1);
        }
         int ans=func(0,0,c,t,dp);
        if(ans!=Integer.MAX_VALUE)return ans;
        return -1;
    }
}