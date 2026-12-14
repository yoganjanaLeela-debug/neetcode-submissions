class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer>arr=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        int value=target-nums[i];
        if(arr.containsKey(value)){
            return new int[]{arr.get(value),i};
        }
        arr.put(nums[i],i);
       }
       return new int[]{};
    }
}
