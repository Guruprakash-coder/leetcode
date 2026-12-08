class Solution {
    public int minimumAverageDifference(int[] nums) {
        long suf=0;
        int n=nums.length;
        if(n==1) return 0;
        for(int i=1;i<n;i++){
            suf+=nums[i];
        }
        System.out.println(suf);
        long curr=nums[0];
        long min=Math.abs(curr - (suf/(n-1)));
        int ind=0;
        for(int i=1;i<n;i++){
            suf-=nums[i];
            curr+=nums[i];
            long right=(i==n-1)?0:(suf/(n-i-1));
            if(min>Math.abs(((curr/(i+1))-right))){
                min=Math.abs((curr/(i+1))-right);
                ind=i;
            }
        }
        return ind;
    }
}