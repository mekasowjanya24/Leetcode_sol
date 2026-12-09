class Solution {
    public int trap(int[] height) {
        int n=height.length;
        Stack<Integer>st1=new Stack<>();
        int ng[]=new int[n];
        int sum=0;
        for(int i=n-1;i>=0;i--){
            while(!st1.empty() && height[i]>=st1.peek())st1.pop();
            st1.push(height[i]);
            ng[i]=st1.get(0);
            
        }
      
        Stack<Integer>st2=new Stack<>();
        int pg[]=new int[n];
        for(int i=0;i<n;i++){
            while(!st2.empty() && height[i]>=st2.peek())st2.pop();
              st2.push(height[i]);
            pg[i]=st2.get(0);
          
        }
        
        for(int i=0;i<n;i++){
            height[i]=Math.min(ng[i],pg[i])-height[i];
            if(height[i]>0)
            sum=sum+height[i];
        }
        return sum;
    }
}