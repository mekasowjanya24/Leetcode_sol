class Solution {
    public int minOperations(int[] nums, int x) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
        }
        int target=sum-x;
        if (target < 0) return -1;
        if (target == 0) return nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        int prefix=0;
        int max_count=0;
        int len=0;
        for(int i=0;i<nums.length;i++){
           prefix= prefix+nums[i];
            if(prefix==target)
            len=i+1;
            int key=prefix-target;
            if(map.containsKey(key))
            len=i-map.get(key);
            map.put(prefix,i);
            max_count=Math.max(max_count,len);
        }

       if(max_count!=0)
       return (nums.length-max_count);
       else
       return -1;

        
    }
}