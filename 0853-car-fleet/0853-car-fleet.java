class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n=position.length;
        int ans=0;
        int[][] temp=new int[n][2];
        for(int i=0;i<n;i++){
            temp[i][0]=position[i];
            temp[i][1]=speed[i];
        }

        Arrays.sort(temp,(a,b)->b[0]-a[0]);
        float max=(float)(target-temp[0][0])/temp[0][1];
        int fleet=1;
        for(int i=0;i<n;i++){
            float time=(float)(target-temp[i][0])/temp[i][1];
            if(time>max){
               fleet++;
               max=time; 
            } 
        }
        return fleet;
    }
}