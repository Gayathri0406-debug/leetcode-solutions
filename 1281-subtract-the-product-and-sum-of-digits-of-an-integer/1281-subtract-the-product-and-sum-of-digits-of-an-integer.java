class Solution {
    public int subtractProductAndSum(int n) {
        int div=1;int pro=1;int sum=0;
        while(div<=n){
            int ld=(n%(div*10)/div);
            pro*=ld;
            sum+=ld;
            div=div*10;

        }
        return pro-sum;
    }
}