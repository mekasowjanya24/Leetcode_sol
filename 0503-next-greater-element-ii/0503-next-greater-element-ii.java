class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer>st=new Stack<>();
        int ans[]=new int[n];
        for(int i=2*n-1;i>=0;i--){
            while(!st.empty() && nums[st.peek()%n]<=nums[i%n])st.pop();
            
            ans[i%n]=st.empty()?-1:nums[(st.peek()%n)];
            st.push(i);
        }
        return ans;
    }
}