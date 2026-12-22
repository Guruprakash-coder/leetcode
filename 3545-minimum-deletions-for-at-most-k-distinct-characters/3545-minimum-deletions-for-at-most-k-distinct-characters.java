class Solution {
    public int minDeletion(String s, int k) {
        Set<Character> set=new HashSet<>();
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
            set.add(ch);
        }
        int ans=0;
        if(set.size()<=k) return 0;
        HashMap<Integer,List<Character>> m=new HashMap<>();
        int max=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                m.putIfAbsent(freq[i],new ArrayList<>());
                m.get(freq[i]).add((char)('a'+i));
                max=Math.max(max,freq[i]);
            }
            
        }
        for(int i=1;i<=max;i++){
            if(m.containsKey(i)){
                while(!m.get(i).isEmpty()){
                    ans+=i;
                    char chd=m.get(i).get(0);
                    set.remove(chd);
                    m.get(i).remove(0);
                    if(set.size()==k){
                        return ans;
                    }
                }
            }
        }
        return ans;

    }
}