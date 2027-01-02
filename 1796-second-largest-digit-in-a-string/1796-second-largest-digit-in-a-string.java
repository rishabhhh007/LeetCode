class Solution {
    public int secondHighest(String s) {
       int max1=-1;
       int max2=-1;
       int n=s.length();
       for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int t=(int)ch-'0';
                if(t>max1){
                    max2=max1;
                    max1=t;
                }else if(t<max1 && t>max2){
                    max2=t;
                }
            }
       }
       return max2;
    }
}