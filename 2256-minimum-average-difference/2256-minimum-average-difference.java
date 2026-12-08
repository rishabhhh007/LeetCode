class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ans=Integer.MAX_VALUE;
        int index=-1;
        long[] psum=new long[n];
        psum[0]=nums[0];
        long tsum=nums[0];
        for(int i=1;i<n;i++){
            psum[i]=psum[i-1]+nums[i];
            tsum+=nums[i];
        }

        for(int i=0;i<n;i++){
            int first=(int)Math.abs(psum[i]/(i+1));
            int sec=0;

            if(i<n-1){
                sec=(int)Math.abs((tsum-psum[i])/(n-i-1));
            }

            int avg=Math.abs(first-sec);
            if(avg<ans){
                ans=avg;
                index=i;
            }
        }

        return index;
    }
}