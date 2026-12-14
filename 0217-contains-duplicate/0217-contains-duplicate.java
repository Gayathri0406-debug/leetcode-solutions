class Solution {
    public boolean containsDuplicate(int[] nums) {
       HashSet<Integer> list = new HashSet<>();
       for(int i=0;i<nums.length;i++){
        list.add(nums[i]);
       }
      if(list.size()==nums.length){
        return false;
      }
      return true;
    }}