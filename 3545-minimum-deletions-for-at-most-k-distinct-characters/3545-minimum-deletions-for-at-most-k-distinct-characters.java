class Solution {
    public int minDeletion(String s, int k) {
        int ans=0;
        int[] freq=new int[26];
        int dis=0;
        for(char c:s.toCharArray()){
            freq[c-'a']++;    
        }
        List<Integer> temp=new ArrayList<>();
        for(int i:freq){
            if(i>0) temp.add(i);
        }
        Collections.sort(temp);
        int t=temp.size()-k;
        for(int i=0;i<t;i++){
            ans+=temp.get(i);
        }
        return ans;

    }
}