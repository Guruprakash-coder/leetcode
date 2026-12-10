class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        Map<Integer,Integer> pos=new HashMap<>();
        for(int i=0;i<n;i++){
            pos.put(nums[i],i);
        }
        for(int[] op:operations){
            int a=op[0];
            int b=op[1];
            int index=pos.get(a);
            nums[index]=b;
            pos.remove(a);
            pos.put(b,index);
        }
        return nums;
    }
}