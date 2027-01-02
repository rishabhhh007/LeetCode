class Solution {
    public int maximumUnits(int[][] boxTypes, int t) {
        int n=boxTypes.length;
        int ans=0;
        int temp=0;
        Arrays.sort(boxTypes,(a,b)->Integer.compare(b[1],a[1]));
        for(int[] i:boxTypes){
            int a=i[0];
            int b=i[1];

            if(temp+a<t){
                ans+=a*b;
                temp+=a;
            }else{
                ans+=(t-temp)*b;
                return ans;
            }
        }
        return ans;
    }
}


