class Solution {
    int s=0;
    public int[] runningSum(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            nums[i]=sum(nums[i]);
        }

        return nums;
    } 
    public int  sum(int num){
     
       s+=num;
       return s;
    }
}