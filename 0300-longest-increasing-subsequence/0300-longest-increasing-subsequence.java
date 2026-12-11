class Solution {
    public int lengthOfLIS(int[] a) {
        int n=a.length;
        int dp[]=new int[n+1];
        Arrays.fill(dp,1);
        int ans=1;
        for(int i=1;i<n;i++){
         for(int j=0;j<i;j++){
            if(a[i]>a[j])dp[i]=Math.max(dp[i],dp[j]+1);
         }
         ans=Math.max(dp[i],ans);
        }
        return ans;
    }

}