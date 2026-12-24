class Solution {
    public int firstMissingPositive(int[] arr) {
        int i=0;
         int n=arr.length;
        

        while(i<arr.length){

             if(arr[i]>arr.length ||arr[i]<=0){
                i++;
                continue;
             }
            int c =arr[i]-1;
           
            if(arr[i]!=arr[c]){
                int t=arr[i];
                arr[i]=arr[c];
                arr[c]=t;
            }
            else i++;
        }
        
    

       for(int j=0;j<arr.length;j++){
       if(arr[j]!=j+1)return j+1;
       }
       
            
       return n+1;
    }
}