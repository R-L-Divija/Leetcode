class Solution {
    public int func(int i,int s,int a[],int t){
         int n=a.length;
         
         if(n==i){
            if(s==t)return 1;
            return 0;
         }
        
         

         int ta=func(i+1,s+a[i],a,t);
         int nt=func(i+1,s-a[i],a,t);

         return ta+nt;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return func(0,0,nums,target);
    }
}