class Solution {
    public int countDigits(int num) {
         int count=0;
         int div=1;
         while(div<=num){
            int ld=(num%(div*10)/div);
            if(num%ld==0){
            count++;
            }
            div=div*10;
         }
         return count;
    }}
