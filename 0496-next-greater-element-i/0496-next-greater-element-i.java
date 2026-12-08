class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        Stack<Integer>st=new Stack<>();
        int ans[]=new int[n1];
        int ind=0;
        for(int i=n2-1;i>=0;i--){
            while(!st.empty() && st.peek()<=nums2[i]){
                st.pop();
            }
            map.put(nums2[i],st.empty()?-1:st.peek());
            st.push(nums2[i]);  
            
        }
        for(int i=0;i<n1;i++){
            ans[ind]=map.get(nums1[i]);
            ind++;   
        }
        return ans;
        
    }
}