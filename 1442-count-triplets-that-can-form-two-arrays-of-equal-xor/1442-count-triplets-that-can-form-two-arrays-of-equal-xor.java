class Solution {
    public int countTriplets(int[] arr) {
        int n=arr.length;
        int[] px=new int[n+1];
        px[0]=0;
        for(int i=1;i<=n;i++){
            px[i]=px[i-1]^arr[i-1];
        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(px[i]==px[j+1]) ans+=j-i;
            }
        }
        return ans;
    }
}