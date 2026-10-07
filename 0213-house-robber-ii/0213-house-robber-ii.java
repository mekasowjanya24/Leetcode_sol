class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int prev=nums[0];
        int prev2=0;
        for(int i=1;i<nums.length-1;i++){
            int take=nums[i];
            if(i>1)
            take=take+prev2;
            int nottake=0+prev;
            int curr=Math.max(take,nottake);
            prev2=prev;
            prev=curr;
        }

        int p1=nums[1];
        int p2=0;
        for(int i=2;i<nums.length;i++){
            int take=nums[i]+p2;
            int nottake=0+p1;
            int c=Math.max(take,nottake);
            p2=p1;
            p1=c;
        }
        return Math.max(prev,p1);
        
    }
}