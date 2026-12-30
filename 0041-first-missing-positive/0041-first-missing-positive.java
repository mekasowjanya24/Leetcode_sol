class Solution {
    public int firstMissingPositive(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int max_ele=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max_ele=Math.max(max_ele,nums[i]);
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int i=1;
        while(i<max_ele){
            if(map.containsKey(i))
            i++;
            else return i;
        }
        
        return (max_ele>0)?max_ele+1:1;
    }
}