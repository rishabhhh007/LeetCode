class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> s=new HashSet<>();
        for(int i:nums){
            s.add(i);
        }
        for(int i:nums){
            if(!s.contains(reverse(i))){
                return i;
            }
        }
        return -1;

    }
    int reverse(int n){
        int ans=0;
        String str=n+"";
        for(int i=str.length()-1;i>=0;i--){
            ans=ans*10+(str.charAt(i)-'0');
        }
        return ans;
    }
}