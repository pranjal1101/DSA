class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans=new ArrayList<>();
        HashSet<String> set=new HashSet<>();
        int l=0,r=10;
        while(r<=s.length()){
            if(!set.contains(s.substring(l,r))) set.add(s.substring(l,r));
            else{
                if(!ans.contains(s.substring(l,r))) ans.add(s.substring(l,r));
            }
            l++;
            r++;
        }
        return ans;
    }
}