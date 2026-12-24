class Solution {
    public int leastInterval(char[] tasks, int n) {
        //1)Find freq of Each char
        int ch[]=new int[26];
        for(char c:tasks){
            ch[c-'A']++;
        }
        //2)find max count
        int max=0;
        for(int x:ch){
            max=Math.max(max,x);
        }
        //3)find how many elements has this max count
        int n1=0;
        for(int c:ch){
            if(c==max)n1++;
        }

        return Math.max(tasks.length,(max-1)*(n+1)+n1);

    }
}