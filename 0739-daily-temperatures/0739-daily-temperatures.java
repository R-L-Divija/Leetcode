class Solution {
    public int[] dailyTemperatures(int[] t) {
        int n=t.length;
        int ans[]=new int[n];
       Stack<Integer>st=new Stack<>();
    
        for(int i=n-1;i>=0;i--){
             int c=0;
             while(!st.isEmpty()&&t[st.peek()]<=t[i]){
                st.pop();
                c++;
             }
             if(!st.isEmpty()){
                ans[i]=st.peek()-i;
             }else ans[i]=0;
           
             st.push(i);
        }
      return ans;
    }
}