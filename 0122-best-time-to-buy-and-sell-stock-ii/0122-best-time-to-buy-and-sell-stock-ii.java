class Solution {
    public int maxProfit(int[] p) {
        
        int sell=0;
        for(int i=1;i<p.length;i++){
            if(p[i]>p[i-1]){
                sell+=p[i]-p[i-1];
            }
        }
        return sell;
    }
}