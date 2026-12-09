class Solution {
    public int titleToNumber(String s) {
        int a=0;
        for(int i=0;i<s.length();i++){
         int v=s.charAt(i)-'A'+1;
         a=a*26+v;
        }
        return a;
    }
}