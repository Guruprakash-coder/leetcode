class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> map=new HashMap<>();
        for(char[] m:mappings){
            map.computeIfAbsent(m[0],k-> new HashSet<>()).add(m[1]);
        }

        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            boolean flag=true;
            for(int j=0;j<m;j++){
                char a=sub.charAt(j);
                char b=s.charAt(i+j);
                if(a==b) continue;
                if(!map.containsKey(a) || !map.get(a).contains(b)){
                    flag=false;
                    break;
                }
            }
            if(flag) return true;
        }
        return false;
    }
    // public boolean matchReplacement(String s, String sub, char[][] mappings) {
    //     char[] subs=sub.toCharArray();
    //     List<String> lis=new ArrayList<>();
    //     Map<Character,List<Character>> m=new HashMap<>();
    //     for(char[] map:mappings){
    //         if(!m.containsKey(map[0])){
    //             m.put(map[0],new ArrayList<>());
    //         }
    //         m.get(map[0]).add(map[1]);
    //     }
    //     f(sub,m,0,lis,new StringBuilder());
    //     for(String st:lis){
    //         if(s.contains(st)) return true;
    //     }
    //     return false;
    // }
    // private void f(String s,Map<Character,List<Character>> map,int ind,List<String> ans,StringBuilder curr){
    //     if(ind==s.length()){
    //         ans.add(curr.toString());
    //         return;
    //     }
    //     char ch=s.charAt(ind);
    //     curr.append(ch);
    //     f(s,map,ind+1,ans,curr);
    //     curr.deleteCharAt(curr.length()-1);

    //     if(map.containsKey(ch)){
    //         for(char c:map.get(ch)){
    //             curr.append(c);
    //             f(s,map,ind+1,ans,curr);
    //             curr.deleteCharAt(curr.length()-1);
    //         }
    //     }
    // }

}