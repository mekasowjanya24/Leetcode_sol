class Solution {
    public boolean isPowerOfFour(int n) {
        boolean ispowerOfTwo=n>0 && (n&(n-1))==0;
        return ispowerOfTwo && n%3==1;
        
    }
}