class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;

        for(int i:nums){
            int abs=Math.abs(i);
            if(abs>Math.abs(max1)){
                max2=max1;
                max1=i;
            }else if(abs>Math.abs(max2)){
                max2=i;
            }
        }
        if(max1==0||max2==0) return 0;
        
        long pos=100000;
        long neg =-100000;

        long ans1=(long) max1*max2*pos;
        long ans2=(long) max1*max2*neg;

        return Math.max(ans1,ans2);

    }
}