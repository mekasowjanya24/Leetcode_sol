class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        
        int n=nums.length;
        int cnt=0;
        int prefix=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
                prefix=prefix+nums[i];
                if(prefix==goal)
                cnt++;
                
                    int key=prefix-goal;
                    if(map.containsKey(key))
                    cnt=cnt+map.get(key);
                    map.put(prefix,map.getOrDefault(prefix,0)+1);
                
        }
        return cnt;
    }
}