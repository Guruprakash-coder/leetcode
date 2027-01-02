class Solution {
    public int secondHighest(String s) {
        boolean[] ispresent=new boolean[10];
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                ispresent[ch-'0']=true;
            }
        }
        boolean checkpoint=false;
        for(int i=9;i>=0;i--){
            if(ispresent[i] && !checkpoint){
                checkpoint=true;
                continue;
            }
            if(ispresent[i] && checkpoint) return i;
        }
        return -1;
    }
}