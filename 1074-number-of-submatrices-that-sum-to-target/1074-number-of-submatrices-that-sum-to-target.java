class Solution {
    public int numSubmatrixSumTarget(int[][] mat, int x) {

        int n=mat.length;
        int m=mat[0].length;

        int ps[][]=new int[n+1][m+1];

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                ps[i][j]=ps[i-1][j]+ps[i][j-1]-ps[i-1][j-1]+mat[i-1][j-1];
            }
        }
       int c1=0;
       
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                   for(int r=i+1;r<=n;r++){
                    for(int c=j+1;c<=m;c++){
             int s=ps[r][c]+ps[i][j]-ps[i][c]-ps[r][j];
               if(x==s)c1++;
                    }
                   }

       
                }
            }
        
        return c1;
    }
}