class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        int[] freq=new int[101];
        for(int i:bulbs){
            freq[i]++;
            
        }
        for(int i=1;i<101;i++){
            if(freq[i]%2!=0) ans.add(i);
        }
        return ans;
    }
}