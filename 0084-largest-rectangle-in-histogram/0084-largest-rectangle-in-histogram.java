class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer>st1=new Stack<>();
        int ns[]=new int [n];
        for(int i=n-1;i>=0;i--){
            while(!st1.empty() && heights[i]<=heights[st1.peek()])st1.pop();
            ns[i]=(st1.empty())?n:st1.peek();
            st1.push(i);
        }
        Stack <Integer>st2=new Stack<>();
        int ps[]=new int[n];
        for(int i=0;i<n;i++){
            while(!st2.empty() && heights[i]<=heights[st2.peek()])st2.pop();
            ps[i]=(st2.empty())?-1:st2.peek();
            st2.push(i);
        }
        int max_area=0;
        for(int i=0;i<n;i++){
            int w=(ns[i]-ps[i])-1;
            int area=w*heights[i];
            max_area=Math.max(max_area,area);
        }
        return max_area;
    }
}