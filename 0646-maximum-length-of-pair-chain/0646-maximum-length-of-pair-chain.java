class Solution {
    public int findLongestChain(int[][] pairs) {
        int n=pairs.length;
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        int ans=1;
        int temp=pairs[0][1];
        for(int i=1;i<n;i++){
            int a=pairs[i-1][0];
            int b=pairs[i][1];

            if(pairs[i][0]>temp){
                ans++;
                temp=pairs[i][1];
            }
        }
        return ans;
        
    }
}