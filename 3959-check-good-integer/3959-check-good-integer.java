class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int sqsum=0;
        int div=1;
        while(div<=n){
            int ld=n%(div*10)/div;
            sum+=ld;
            sqsum+=(ld*ld);
            div=div*10;
        } 
        return sqsum-sum>=50;
    }
}