class Solution {
    public int minimumBuckets(String hamsters) {
        int cnt =0;
        int ans=0;
        int n=hamsters.length();
        StringBuilder sb=new StringBuilder(hamsters);
        for(int i=0;i<n;i++){
            char c=hamsters.charAt(i);
            if(c=='H'){
                if(i<n-1 && sb.charAt(i+1)=='C') continue;
                if(i>0 && sb.charAt(i-1)=='C') continue;
                if( i<n-1 && sb.charAt(i+1)=='.'){
                    sb.setCharAt(i+1,'C');
                }else if(i>0 && sb.charAt(i-1)=='.'){
                    sb.setCharAt(i-1,'C');
                }else{
                    return -1;
                }
            }
        }

        for(char c:sb.toString().toCharArray()){
            if(c=='C') ans++;
        }
        return ans;
    }
}