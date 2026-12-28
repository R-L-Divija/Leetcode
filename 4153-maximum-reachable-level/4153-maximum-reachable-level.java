class Solution {
    public int maxLevel(int x, int f, int s, int t) {
        while(x<100){
           int c= (x<70)?f:s;
           if(t<c)return x;
           t-=c;
           x++;
        }
        return x;
    }
}