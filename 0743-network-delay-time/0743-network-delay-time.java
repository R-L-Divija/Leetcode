class Solution {
    public int networkDelayTime(int[][] ed, int V, int k) {
        ArrayList<ArrayList<int []>>adj=new ArrayList<>();
        for(int i=0;i<=V;i++){
            adj.add(new ArrayList<>());
        }
        for(int e[]:ed){
            int x=e[0];
            int y=e[1];
            int z=e[2];
            adj.get(x).add(new int[]{y,z});
        }
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        int dis[]=new int[V+1];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[k]=0;
        pq.add(new int[]{0,k});
        while(!pq.isEmpty()){
             int t[]=pq.poll();
             int d=t[0];
             int node=t[1];
            if(d>dis[node])continue;
             for(int x[]:adj.get(node)){
                int val=x[0];
                int wt=x[1];
                if(wt+d<dis[val]){
                    dis[val]=wt+d;
                    pq.add(new int[]{dis[val],val});
                }
                
             }
        }
        int max=0;
        for(int i=1;i<=V;i++){
            if(dis[i]==Integer.MAX_VALUE)return -1;
         max=Math.max(max,dis[i]);
        }
        return max;
    }
}