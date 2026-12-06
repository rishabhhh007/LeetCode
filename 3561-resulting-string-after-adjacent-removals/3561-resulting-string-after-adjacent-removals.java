class Solution {
    public String resultingString(String s) {
        // #1 TLE
        // StringBuilder sb=new StringBuilder();
        // boolean find=true;
        // Stack<Character> st=new Stack<>();
        // s.chars().forEach(c->st.push((char)c));
        // while(find){
        //     find=false;
        //     for(int i=1;i<st.size();i++){
        //         if((Math.abs(st.get(i)-st.get(i-1))==1) || (st.get(i)=='a' && st.get(i-1)=='z') || (st.get(i)=='z' && st.get(i-1)=='a')){
        //             st.remove(i);
        //             st.remove(i-1);
        //             find=true;
        //             break;
        //         }
        //     }
        // }
        // for(char e:st){
        //     sb.append(e);
        // }
        // return sb.toString();

        
        // #2 TLE
        // StringBuilder sb=new StringBuilder();
        // List<Character> temp=new ArrayList<>();
        // for(int i=0;i<s.length();i++){
        //     temp.add(s.charAt(i));
        // }
        // if(s.length()<2) return s;
        // int l=0;
        // int r=1;
        // while(r<temp.size()){
        //     if(Math.abs(temp.get(l)-temp.get(r))==1 || Math.abs(temp.get(l)-temp.get(r))==25){
        //         temp.remove(r);
        //         temp.remove(l);
        //         if(l>0) l-=1;
        //         r=l+1;
        //     }else{
        //         l++;
        //         r++;
        //     }
        // }
        // for(char c:temp){
        //     sb.append(c);
        // }
        // return sb.toString();

        StringBuilder sb=new StringBuilder();
        Deque<Character> d=new ArrayDeque<>();

        for(char c:s.toCharArray()){
            if(!d.isEmpty()){
                char peeche=d.peek();

                if(Math.abs(c-peeche)==1 || Math.abs(c-peeche)==25){
                    d.pop();
                    continue;
                }
            }
            d.push(c);
        }

        while(!d.isEmpty()){
            sb.append(d.removeLast());
        }

        return sb.toString();

        // #finally sbhi pass huyeeeee
    }
}