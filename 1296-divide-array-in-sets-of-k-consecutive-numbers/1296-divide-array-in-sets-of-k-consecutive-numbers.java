class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
        int n=nums.length;

        for(int x:nums){
           map.put(x,map.getOrDefault(x,0)+1);
        }

        while(!map.isEmpty()){
            int f=map.firstKey();
            for(int i=f;i<f+k;i++){

                if(!map.containsKey(i))return false;

                map.put(i,map.get(i)-1);
                if(map.get(i)==0)map.remove(i);
            }
        }
return true;
    }
}