class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length())return "";
       
       HashMap<Character,Integer>map=new HashMap<>();
       for(char x:t.toCharArray()){
        map.put(x,map.getOrDefault(x,0)+1);
       }
       int l=0;
       int c=0;
       int min=Integer.MAX_VALUE;
       int st=0;

       for(int r=0;r<s.length();r++){
        char ch=s.charAt(r);
        if(map.containsKey(ch)){
            map.put(ch,map.get(ch)-1);
            if(map.get(ch)>=0)c++;
        }
        while(c==t.length()){
            if(r-l+1<min){
                min=r-l+1;
                st=l;
            }
        char lc=s.charAt(l);
        if(map.containsKey(lc)){
            map.put(lc,map.get(lc)+1);
            if(map.get(lc)>0)c--;
        }
        l++;
       }}

     return min==Integer.MAX_VALUE?"":s.substring(st,st+min);




        

    }
}