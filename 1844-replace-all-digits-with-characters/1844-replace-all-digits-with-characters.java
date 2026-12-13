class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=1;i<n;i+=2){
            char c=s.charAt(i-1);
            sb.append(c);
            int m=c-'0';
            int k=s.charAt(i)-'0';
            m+=k;
            char temp=(char)(m+'0');
            sb.append(temp);

        }
        if(n%2!=0) sb.append(s.charAt(n-1));
        return sb.toString();
    }
}