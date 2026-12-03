class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int prefix=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            prefix=prefix+nums[i];
            if(prefix==k)
            count++;
         
            int keys=prefix-k;
            if(map.containsKey(keys)){
                count=count+map.get(keys);
            }
        map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        
        return count;
    }
}