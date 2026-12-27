class Solution {
    public int largestRectangleArea(int[] h) {
        Stack<Integer>p=new Stack<>();
        ArrayList<Integer>p1=new ArrayList<>();

        for(int i=0;i<h.length;i++){
            while(!p.isEmpty() && h[p.peek()]>=h[i])p.pop();
            if(p.isEmpty())p1.add(-1);
            else p1.add(p.peek());
            p.push(i);
        }

        Stack<Integer>q=new Stack<>();
        ArrayList<Integer>q1=new ArrayList<>();

        for(int i=h.length-1;i>=0;i--){
            while(!q.isEmpty() && h[q.peek()]>=h[i])q.pop();
            if(q.isEmpty())q1.add(h.length);
            else q1.add(q.peek());
            q.push(i);
        }
      Collections.reverse(q1);
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<h.length;i++){
            int w=q1.get(i)-p1.get(i)-1;
            int a=w*h[i];
            ans=Math.max(ans,a);
        }
        return ans;
    }
}