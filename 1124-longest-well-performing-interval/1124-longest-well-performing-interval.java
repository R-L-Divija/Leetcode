class Solution {
    public int longestWPI(int[] hours) {
        int n=hours.length;
        int ps[]=new int[n+1];

        HashMap<Integer,Integer>map=new HashMap<>();
        if(hours[0]>8){
            ps[0]=1;
        }else{
            ps[0]=-1;
        }
        for(int i=1;i<n;i++){
            if(hours[i]>8){
                ps[i]=ps[i-1]+1;
            }else{
                ps[i]=ps[i-1]-1;
            }
            
        }
       int max=0;
       for(int i=0;i<n;i++){
      if(ps[i]>0)max=i+1;
      else{
        if(map.containsKey(ps[i]-1)){
        max=Math.max(max,i-map.get(ps[i]-1));
        }

      }
        map.putIfAbsent(ps[i],i);
       }
       return max;
    }
}