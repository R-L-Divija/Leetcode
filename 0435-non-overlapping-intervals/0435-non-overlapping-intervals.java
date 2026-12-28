class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->a[1]-b[1]);
        int c=0;

        int ps=arr[0][0];
        int pe=arr[0][1];

        for(int i=1;i<arr.length;i++){
            int x=arr[i][0];
            int y=arr[i][1];

            if(pe>x){
                c++;
                continue;
            }
            ps=x;
            pe=y;
        
        }
return c;
    }
}