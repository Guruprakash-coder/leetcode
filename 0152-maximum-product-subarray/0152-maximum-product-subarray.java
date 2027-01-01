class Solution {
    public int maxProduct(int[] nums) {
        int pref=1;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) {
                max=Math.max(max,0);
                pref=1;
                continue;
            }
            pref*=nums[i];
            max=Math.max(pref,max);
        }
        int suff=1;
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]==0){
                max=Math.max(max,0);
                suff=1;
                continue;
            }
            suff*=nums[i];
            max=Math.max(max,suff);

        }
        return max;
    }
}