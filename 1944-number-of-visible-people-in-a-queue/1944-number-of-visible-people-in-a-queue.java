class Solution {
    public int[] canSeePersonsCount(int[] h) {
        //next greater count\
        int n=h.length;
        Stack<Integer>st=new Stack<>();
        int ans[]=new int[h.length];
        int c=0;
        for(int i=n-1;i>=0;i--){
            c=0;
            while(!st.isEmpty() && st.peek()<h[i]){
                st.pop();
                c++;
            }
            if(!st.isEmpty())c++;

            ans[i]=c;
            st.push(h[i]);

        }
        return ans;
    }
}