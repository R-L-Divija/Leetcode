class Solution {
    public int func(int i,int s,int n[],int tar){
        if(i==n.length){
            if(s==tar)return 1;
            return 0;
        }
        int t=func(i+1,s+n[i],n,tar);
        int nt=func(i+1,s-n[i],n,tar);
        return t+nt;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return func(0,0,nums,target);
    }
}