class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int left=0;
        int sum=0;
        int min_val=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
            while(sum>=target){
                min_val=Math.min(min_val,i-left+1);
                sum=sum-nums[left++];
            }

        }
        return min_val==Integer.MAX_VALUE?0:min_val;
    }
}