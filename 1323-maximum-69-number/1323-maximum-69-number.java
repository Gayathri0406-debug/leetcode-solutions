class Solution {
    public int maximum69Number (int num) {
        int div=1;
        int add=0;
        while(div<=num){
            int ld=(num%(div*10)/div);
            if(ld==6){
               add=div*3;
            }
            div=div*10;
        }
        return num+add;
    }
}