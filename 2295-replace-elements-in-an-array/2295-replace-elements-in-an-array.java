class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> m=new HashMap<>();
        int ml=operations.length;
        int n=nums.length;
        for(int i=0;i<n;i++){
            m.put(nums[i],i);
        }

        for(int[] i:operations){
            int val1=i[0];
            int val2=i[1];

            if(m.containsKey(val1)){
                m.put(val2,m.get(val1));
                m.remove(val1);
            }
        }
        int[] ans=new int[n];
        for(int i:m.keySet()){
            int idx=m.get(i);
            ans[idx]=i;
        }
        return ans;
    }
}