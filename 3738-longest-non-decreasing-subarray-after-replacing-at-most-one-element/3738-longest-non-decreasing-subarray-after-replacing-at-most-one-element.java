class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];
        int ans=0;
        Arrays.fill(left,1);
        Arrays.fill(right,1);

        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i]){
                left[i]=left[i-1]+1;
            }
            ans=Math.max(ans,left[i]);
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i+1]>=nums[i]){
                right[i]=right[i+1]+1;
            }
        }
        ans=Math.min(ans+1,n);
        for(int i=1;i<n-1;i++){
            if(nums[i-1]<=nums[i+1]){
                ans=Math.max(left[i-1]+right[i+1]+1,ans);
            }
        }
        return ans;
    }
}