class Solution {
    public int minKBitFlips(int[] nums, int k) {
        Deque<Integer>dq=new ArrayDeque<>();
        int c=0;
        for(int i=0;i<nums.length;i++){
            if(!dq.isEmpty() && dq.peekFirst()+k<=i){
                dq.pollFirst();
            }
            if(dq.size()%2==0){
                if(nums[i]==0){
                    if(i+k>nums.length)return -1;
                    c++;
                    dq.addLast(i);
                }
            }else{
                if(nums[i]==1){
                    if(i+k>nums.length)return -1;
                    c++;
                    dq.addLast(i);
            }

            }
        }
        return c;
    }
}