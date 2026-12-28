class Solution {
    public int[][] insert(int[][] a1, int[] a2) {
          ArrayList<int []>p=new ArrayList<>();
          for(int i=0;i<a1.length;i++){
          p.add(a1[i]);
          }
          p.add(a2);
        Collections.sort(p,(a,b)->Integer.compare(a[0],b[0]));
        int ps=p.get(0)[0];
        int pe=p.get(0)[1];
      

       ArrayList<int []>ans=new ArrayList<>();
        
        for(int i=1;i<p.size();i++){
            int x=p.get(i)[0];
            int y=p.get(i)[1];
              if(pe<x){
                ans.add(new int[]{ps,pe});
                ps=x;
                pe=y;
                }
              else {
                 pe=Math.max(pe,y);
              }
        }
       
         ans.add(new int[]{ps,pe});
          
        return ans.toArray(new int[ans.size()][]);
    }
}