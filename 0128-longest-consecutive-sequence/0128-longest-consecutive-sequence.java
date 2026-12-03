class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>st=new HashSet<>();
        for(int num:nums){
            st.add(num);
        }
        int max_val=0;
        for(int num:st){
            if(!st.contains(num-1)){
                int curr=num;
                int len=1;
                while(st.contains(curr+1)){
                    curr++;
                    len++;
                }
                max_val=Math.max(max_val,len);
            }
        }
        return max_val;
    }
}