class Solution {
    public String shortestPalindrome(String s) {
        String rev=new StringBuilder(s).reverse().toString();
        String str=s+"#"+rev;
        int l=0;
        int j=1;
        int n=str.length();
        int lps[]=new int[n];
        while(j<n){
            if(str.charAt(l)==str.charAt(j)){
                l++;
                lps[j]=l;
                j++;
            }else{
                if(l!=0) l=lps[l-1];
                else {
                    lps[j]=0;
                    j++;
                }
            }
        }
        int k=lps[n-1];
        return rev.substring(0,s.length()-k)+s;
    }
}