class Solution {
    public int longestConsecutive(int[] nums) {
        int max=0;
        HashSet<Integer>set=new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        for(int x:set){
         
         if(!set.contains(x-1)){
            int start=x;
            int len=1;

            while(set.contains(start+1)){
                len++;
                start++;
            }
            max=Math.max(max,len);
         }

        }
        return max;
    }
}