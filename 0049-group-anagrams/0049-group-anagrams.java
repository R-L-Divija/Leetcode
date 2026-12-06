class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>>map=new HashMap<>();
        for(String x:strs){
            char[] c=x.toCharArray();
            Arrays.sort(c);
            String s=new String(c);
            map.putIfAbsent(s,new ArrayList<>());
            map.get(s).add(x);
        }
        return new ArrayList<>(map.values());
    }
}