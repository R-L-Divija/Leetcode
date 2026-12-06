class Solution {
    public String decodeString(String s) {
        Deque<Integer>dq1=new ArrayDeque<>();
        Deque<StringBuilder>dq2=new ArrayDeque<>();
        int n=0;
        StringBuilder cur=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
             n=n*10+(ch-'0');
            }
            else if(ch=='['){
                dq1.push(n);
                dq2.push(cur);
                cur=new StringBuilder();
                n=0;
            }
            else if(ch==']'){
                int q1=dq1.pop();
                StringBuilder q2=dq2.pop();
                String s1=cur.toString();
                cur=q2;
                for(int j=0;j<q1;j++){
                    cur.append(s1);
                }
            }else{
                cur.append(ch);
            }
        }
        return cur.toString();
    }
}