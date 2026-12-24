class Solution {
    public int maximumProduct(int[] nums) {
        int max=0;
        int n=nums.length;
        Arrays.sort(nums);
        int pos1= nums[0]*nums[1]*nums[n-1];
        int pos2=nums[n-1]*nums[n-2]*nums[n-3];
        max=Math.max(pos1,pos2);
        return max;
    }
}