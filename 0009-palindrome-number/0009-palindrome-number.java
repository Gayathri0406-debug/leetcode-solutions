class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int original=x;
        if(x<0){
            return false;
        }
        while(x>0){
            int ld=x%10;
            rev= rev*10+ld;
            x=x/10;
        }
        if(rev==original){
            return true;
} 
return false;
    }
}