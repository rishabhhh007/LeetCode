class Solution {
    public int countSubarrays(int[] nums) {
        int ans=0;
        Set<Integer> s=new HashSet();
        for(int i:nums){
            if(s.contains(i)){
                ans+=1;
            }
            s.add(i);
        }
        return ans;
    }
}