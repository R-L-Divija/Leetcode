class Solution {

    public int func(int x[]){
        Stack<Integer>prev=new Stack<>();
        ArrayList<Integer>res1=new ArrayList<>();

        for(int i=0;i<x.length;i++){
            while(!prev.isEmpty()&& x[i]<=x[prev.peek()])prev.pop();
            if(prev.isEmpty())res1.add(-1);
            else res1.add(prev.peek());
            prev.push(i);
        }
          //next smaller
      Stack<Integer>next=new Stack<>();
      ArrayList<Integer>res2=new ArrayList<>();
      for(int i=x.length-1;i>=0;i--){
        while(!next.isEmpty()&& x[next.peek()]>=x[i])next.pop();
        if(next.isEmpty())res2.add(x.length);
        else res2.add(next.peek());
        next.push(i);
      }  
      
      Collections.reverse(res2);
    int ans=0;
      for(int i=0;i<x.length;i++){
        int w=res2.get(i)-res1.get(i)-1;
        int area=w*x[i];
        ans=Math.max(ans,area);
      }
return ans;
    }
    public int maximalRectangle(char[][] matrix) {
        //traverse each row
        if (matrix.length == 0 || matrix[0].length == 0) {
        return 0;
        }
        int n=matrix.length;
         int m=matrix[0].length;
        int a[][]=new int[n][m];
       

        
          for(int j=0;j<m;j++){
            a[0][j]=matrix[0][j]-'0';
          }

            for(int j=0;j<m;j++){
              for(int i=1;i<n;i++){
                a[i][j] = (matrix[i][j] == '1') ? a[i - 1][j] + 1 : 0;
            }
        }
        int max=0;
        for(int x[]:a){
            int y=func(x);
            max=Math.max(y,max);
        }
     return max;
    }
}