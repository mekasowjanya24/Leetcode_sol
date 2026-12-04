class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        int cnt=0;
        int prefix=0;
        for(int i=0;i<n;i++){
            prefix=prefix+nums[i];
            if(prefix%k==0)cnt++;
            int key=(prefix%k+k)%k;
            if(map.containsKey(key))
            cnt=cnt+map.get(key);
            map.put(key,map.getOrDefault(key,0)+1);
        }
        return cnt;
    }
}