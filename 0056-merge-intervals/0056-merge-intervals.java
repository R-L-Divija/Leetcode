class Solution {
    public int[][] merge(int[][] arr) {
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));

        int ps=arr[0][0];
        int pe=arr[0][1];

        ArrayList<int[]>temp = new ArrayList<>();
        for(int i=1;i<arr.length;i++){
          
          if(arr[i][0]<=pe){
                pe=Math.max(pe,arr[i][1]);
          }
          else{
            temp.add(new int[]{ps,pe});
            ps=arr[i][0];
            pe=arr[i][1];
          }
        }
        temp.add(new int[]{ps,pe});
        return temp.toArray(new int[temp.size()][]);
    }
}