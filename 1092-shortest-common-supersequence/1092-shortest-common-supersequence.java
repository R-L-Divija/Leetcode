class Solution {
    public String shortestCommonSupersequence(String p, String q) {
      //scs=n+m-LCS

      int n=  p.length();
      int m=q.length();
      
      int dp[][]=new int[n+1][m+1];

      for(int i=1;i<=n;i++){
        for(int j=1;j<=m;j++){
            if(p.charAt(i-1)==q.charAt(j-1)){
                dp[i][j]=1+dp[i-1][j-1];
            }else {
                dp[i][j]=Math.max(dp[i][j-1],dp[i-1][j]);
            }
        }
      }
     StringBuilder t=new StringBuilder(); 
     int i=n,j=m;
     while(i>0&&j>0){
        if(p.charAt(i-1)==q.charAt(j-1)){
            t.append(p.charAt(i-1));
            i--;
            j--;
        }
        else if(dp[i-1][j]>dp[i][j-1]){
            t.append(p.charAt(i-1));
            i--;
        }else{
            t.append(q.charAt(j-1));
            j--;
        }
     }
     while(i>0){
        t.append(p.charAt(--i));
     }
     while(j>0){
        t.append(q.charAt(--j));
     }
     return t.reverse().toString();
    }
}