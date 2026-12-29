class Solution {
    public int largestCombination(int[] candidates) {
        int n=candidates.length;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<32;i++){
            int cnt=0;
            for(int j:candidates){
                if((j&(1<<i))!=0){
                    cnt++;
                }
            }
            max=Math.max(max,cnt);
        }
        return max;
    }
}