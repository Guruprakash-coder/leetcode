class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }else{
                char ch=s.charAt(i);
                if(isconseq(ch,st.peek())){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
    private boolean isconseq(char a,char b){
        int diff=Math.abs((a-'a')-(b-'a'));
        return diff==1||diff==25;
    }
}