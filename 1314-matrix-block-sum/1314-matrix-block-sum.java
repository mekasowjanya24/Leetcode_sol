class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int n1=mat.length;
        int n2=mat[0].length;
        int ans[][]=new int[n1][n2];
        for(int i=0;i<n1;i++){
           
            for(int j=0;j<n2;j++){
                 int sum=0;
                for(int r=Math.max(i-k,0);r<=Math.min(i+k,n1-1);r++){
                    for(int c=Math.max(j-k,0);c<=Math.min(j+k,n2-1);c++){
                      
                        sum=sum+mat[r][c];
                    }
                }
                 ans[i][j]=sum;
            }
           
        }
        return ans;
    }
}