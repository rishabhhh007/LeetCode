class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        int[] temp=new int[n];
        for(int i=0;i<n;i++){
            temp[i]=digisum(nums[i]);
        }

        long ans=0;
        int[] freq=new int[82];
        for(int i=d;i<n;i++) {
            freq[temp[i-d]]++;
            ans+=freq[temp[i]];
        }
        return ans;
    }
    int digisum(int n){
        int ans=0;
        while(n>0){
            int temp=n%10;
            ans+=temp;
            n/=10;
        }
        return ans;
    }
}