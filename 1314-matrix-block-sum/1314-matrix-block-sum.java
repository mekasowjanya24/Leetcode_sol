class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
       int n1=mat.length;
        int n2=mat[0].length;
        int ans[][]=new int[n1][n2];
        int prefix[][]=new int[n1][n2];
        for(int i=0;i<n1;i++){ 
            for(int j=0;j<n2;j++){
                /* 
                 int sum=0;
                for(int r=Math.max(i-k,0);r<=Math.min(i+k,n1-1);r++){
                    for(int c=Math.max(j-k,0);c<=Math.min(j+k,n2-1);c++){
                        sum=sum+mat[r][c];
                    }
                }
                *///brute force sol
                    int top=(i-1>=0)?prefix[i-1][j]:0;
                    int left=(j-1>=0)?prefix[i][j-1]:0;
                    int corner=(i-1>=0 && j-1>=0)?prefix[i-1][j-1]:0;
                    prefix[i][j]=top+left-corner+mat[i][j];
                 
            }
        }
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                int r1=(i-k>=0)?i-k:0;
                int c1=(j-k>=0)?j-k:0;
                int r2=(i+k<n1)?i+k:n1-1;
                int c2=(j+k<n2)?j+k:n2-1;

                int top=(r1-1>=0)?prefix[r1-1][c2]:0;
                int left=(c1-1>=0)?prefix[r2][c1-1]:0;
                int corner=(r1-1>=0 && c1-1>=0)?prefix[r1-1][c1-1]:0;
                mat[i][j]=prefix[r2][c2]-top-left+corner;
            }
        }
        return mat;
        
        //optimal

    }
}