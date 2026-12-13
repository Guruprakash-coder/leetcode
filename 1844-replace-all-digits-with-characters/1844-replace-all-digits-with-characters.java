class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                ans.append(s.charAt(i));
            }else{
                ans.append(shift(s.charAt(i),s.charAt(i-1)));
            }
        }
        return ans.toString();
    }
    private char shift(char ch,char n){
        int num=((int) (ch-'a'+n-'0'))%26;
        return (char)('a'+ num);
    }
}