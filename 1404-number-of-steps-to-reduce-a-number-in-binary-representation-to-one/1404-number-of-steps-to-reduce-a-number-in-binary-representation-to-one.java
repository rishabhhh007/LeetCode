class Solution {
    public int numSteps(String s) {
        int n=s.length();
        int c=0;
        int stp=0;
        for(int i=n-1;i>0;i--){
            int temp=(s.charAt(i)-'0')+c;
            if(temp==1){
                stp+=2;
                c=1;
            }else{
                stp+=1;
            }
        }
        return stp+c;
    }
}

