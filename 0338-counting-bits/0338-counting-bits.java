class Solution {
    public int[] countBits(int n) {
        int ans[]=new int[n+1];
        int ind=0;
        ans[0]=0;
        for(int i=1;i<n+1;i++){
            //ans[i]=ans[i&(i-1)]+1;
            if(i%2==0)
            ans[i]=ans[i/2];
            else
            ans[i]=ans[i-1]+1;
        }
        return ans;
    }
}