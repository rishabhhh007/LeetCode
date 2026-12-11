class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();

        int[] l=new int[n];
        int[] r=new int[n];
        Arrays.fill(l,-1);
        Arrays.fill(r,-1);

        int i=0;
        for(int j=0;j<n;j++){
            while(i<m && s.charAt(j) != t.charAt(i)){
                i++;
            }
            if(i<m){
                l[j]=i;
                i++;
            }
        }
        i=m-1;
        for(int j=n-1;j>=0;j--){
            while(i>=0 && s.charAt(j) != t.charAt(i)){
                i--;
            }
            if(i>=0){
                r[j]=i;
                i--;
            }
        }

        for(int k=0;k<n;k++){
            int p=(k==0)?-1:l[k-1];
            int q=(k==n-1) ?m: r[k + 1];

            if((k==0 || p!=-1)&&
               (k ==n-1 || q!=-1)&&
               p+1<q){
                return true;
            }
        }
        return false;


    }
}