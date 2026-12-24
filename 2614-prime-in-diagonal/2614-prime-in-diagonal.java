class Solution {
    public int diagonalPrime(int[][] nums) {
        int max=0;
        
      for(int i=0;i<nums.length;i++){
        if(prime(nums[i][i])){
         max=Math.max(max,nums[i][i]);
        } if(prime(nums[i][nums.length-1-i])){
            max=Math.max(max,nums[i][nums.length-i-1]);
        }} return max;}
         boolean prime(int num){
            if(num<=1){
                   return false;
            }
            for(int i=2;i*i<=num;i++){
                if(num%i==0){
                    return false;
                }
            }
            return true;
        }}