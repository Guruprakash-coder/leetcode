class Solution {
    public int minimumBuckets(String hamsters) {
        int ans=0;
        char[] ham=hamsters.toCharArray();
        int n=ham.length;
        for(int i=0;i<n;i++){
            if(ham[i]=='H'){
                if(i>0 && ham[i-1]=='D'){
                    continue;
                }
                if(i<n-1 && ham[i+1]=='.'){
                    ham[i+1]='D';
                    ans++;
                }else if(i>0 && ham[i-1]=='.'){
                    ham[i-1]='D';
                    ans++;
                }else{
                    return -1;
                }
            }
        }
        return ans;
    }
}