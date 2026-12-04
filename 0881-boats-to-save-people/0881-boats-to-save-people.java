class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n=people.length;
        Arrays.sort(people);
        int l=0;
        int h=n-1;
        int ans=0;
        while(l<=h){
            if(people[l]+people[h]<=limit){
                // ans++;
                l++;
                // h--;
            }
            ans++;
            h--;
        }
        return ans;
    }
}