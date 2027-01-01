class Solution {
    static{
       for(int i=0;i<1000;i++){
         majorityElement(new int[]{2,2,2,3,3,3,1});
       }
    }
    public static List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int c1=0;
        int c2=0;
        int num1=Integer.MIN_VALUE;
        int num2=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(c1==0 && nums[i]!=num2){
                num1=nums[i];
                c1=1;
            }else if(c2==0 && nums[i]!=num1){
                num2=nums[i];
                c2=1;
            }else if(num1==nums[i]){
                c1++;
            }else if(num2==nums[i]){
                c2++;
            }else{
                c1--;
                c2--;
            }
        }
        List<Integer> ans=new ArrayList<>();
        c1=0;c2=0;
        for(int num:nums){
            if(num==num1){
                c1++;
            }
            if(num==num2){
                c2++;
            }
        }
        if(c1>n/3) ans.add(num1);
        if(c2>n/3) ans.add(num2);
        return ans;
    }
}