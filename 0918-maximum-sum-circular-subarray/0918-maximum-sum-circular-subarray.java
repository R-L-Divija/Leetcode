class Solution {
    public int maxSubarraySumCircular(int[] a) {
        int maxsum=a[0];
        int minsum=a[0];

        int c1=a[0];
        int c2=a[0];
        
        int t=a[0];
        for(int i=1;i<a.length;i++){
             t+=a[i];

             c1=Math.max(a[i],c1+a[i]);
             maxsum=Math.max(maxsum,c1);

             c2=Math.min(a[i],c2+a[i]);
             minsum=Math.min(minsum,c2);
        }
        if(maxsum<0)return maxsum;
        return Math.max(maxsum,t-minsum);
    }
}