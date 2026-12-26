class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bus=new int[101];
        for(int b:bulbs){
            bus[b]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(bus[i]!=0 && bus[i]%2!=0){
                ans.add(i);
            }
        }
        return ans;
    }
}