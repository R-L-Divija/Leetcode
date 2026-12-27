class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int l=0;
        int i=1;
        int n=s.length();
        int lps[]=new int[n];
        while(i<n){
            if(s.charAt(l)==s.charAt(i)){
               l++;
               lps[i]=l;
               i++;
            }
            else{
                if(l!=0){
                    l=lps[l-1];

                }else{
                    lps[i]=0;
                    i++;
                }
            }
        }
        return lps[n-1]>0 &&n%(n-lps[n-1])==0;
    }
}