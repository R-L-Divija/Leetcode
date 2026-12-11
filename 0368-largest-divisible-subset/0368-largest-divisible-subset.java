class Solution {
    public List<Integer> largestDivisibleSubset(int[] a) {
        int n=a.length;
        int dp[]=new int[n+1];
        int p[]=new int[n+1];
          Arrays.fill(dp,1);
          Arrays.fill(p,-1);
          Arrays.sort(a);
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(a[i]%a[j]==0&&dp[i]<dp[j]+1){
                    dp[i]=dp[j]+1;
                    p[i]=j;
                }
            }
        }
        int max=-1;
        int in=-1;
        for(int i=0;i<n;i++){
            if(max<dp[i]){
                max=dp[i];
                in=i;
            }
        }
        List<Integer>q=new ArrayList<>();
        while(in!=-1){
            q.add(a[in]);
           in=p[in];
        }
        return q;
    }
}