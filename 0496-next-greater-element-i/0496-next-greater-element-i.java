class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int ans[]=new int[n1];
        int ind=0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                if(nums1[i]==nums2[j]){
                    if(j==n2-1){
                        ans[ind]=-1;
                        ind++;
                    }
                    for(int k=j+1;k<n2;k++){
                        if(nums2[j]<nums2[k]){
                            ans[ind]=nums2[k];
                            ind++;
                            break;
                        }
                        if(k==n2-1)
                        {
                            ans[ind]=-1;
                            ind++;
                        }
                    }

                }
                
            }
        }
        
        return ans;
    }
}