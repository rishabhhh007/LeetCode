class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l=0;
        int n=words.length;
        for(int i=0;i<n;i++){
            String temp=words[i];
            if(l==s.length()) return true;

            if(temp.charAt(0)==s.charAt(l) && (s.length()-l)>=temp.length()){
                l+=temp.length();
            }else{
                return false;
            }
        }
        if(l<s.length()) return false;
        return true;
    }
}