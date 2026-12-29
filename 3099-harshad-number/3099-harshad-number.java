class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int div=1;
        while(div<=x){
            int ld=x%(div*10)/div;
            sum+=ld;
            div=div*10;
        }
        if(x%sum==0){
            return sum;
        }else{
            return -1;
        }
    }
}