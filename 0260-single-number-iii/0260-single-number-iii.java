class Solution {
    public int[] singleNumber(int[] nums) {
        int ans[]=new int[2];

int xor=0;
for(int num:nums){
    xor=xor^num;
}
int diff=xor&-xor;
int a=0,b=0;
for(int num:nums){
    if((num & diff)!=0)
    a=a^num;
    else
    b=b^num;
}
ans[0]=a;
ans[1]=b;
return ans;
        
    }
}