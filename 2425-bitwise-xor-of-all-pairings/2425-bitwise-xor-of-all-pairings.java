class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        if(n%2==0 && m%2==0)return 0;
        if(n%2==0 && m%2!=0)return findxor(nums1);
        if(n%2!=0 && m%2==0)return findxor(nums2);
        return findxor(nums1)^findxor(nums2);
    }
    public int findxor(int [] nums){
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
        }
        return xor;
    }
}