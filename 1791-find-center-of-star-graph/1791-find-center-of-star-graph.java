class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer>map=new HashMap<>();
        HashSet<Integer>set=new HashSet<>();
        for(int x[]:edges){
            int n=x[0];
            int m=x[1];
            // map.put(n,map.getOrDefault(n,0)+1);
            // map.put(m,map.getOrDefault(m,0)+1);
            if(set.contains(n))return n;
            if(set.contains(m))return m;
            set.add(n);
            set.add(m);
        }
        int max=0;
        int ans=0;
        // for(int x[]:edges){
        //     int n=x[0];
        //     int m=x[1];
            
        //     int s1=map.get(n);
        //     int s2=map.get
        // }
        return -1;
    }
}