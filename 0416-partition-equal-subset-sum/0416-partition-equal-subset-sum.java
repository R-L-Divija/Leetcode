class Solution {
    public boolean func(int i,int s,int tar,int n[],Boolean dp[][]){

      
        if(s==tar)return true;
        if(s>tar||i==n.length)return false;
        if(dp[i][s]!=null)return dp[i][s];

        boolean t=func(i+1,s+n[i],tar,n,dp);
        boolean nt=func(i+1,s,tar,n,dp);
        return dp[i][s]=t||nt;
    }
    public boolean canPartition(int[] nums) {
        int s1=0;
        for(int x:nums){
            s1+=x;
        }
        if(s1%2!=0)return false;
        int t=s1/2;
        Boolean dp[][]=new Boolean[nums.length][t+1];
        return func(0,0,t,nums,dp);
    }
}