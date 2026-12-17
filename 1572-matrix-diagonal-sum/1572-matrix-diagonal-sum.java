class Solution {
    public int diagonalSum(int[][] mat) {
     int sum=0;
     int i=0;
     int j=mat.length-1;
     while(i<mat.length){
        if(i==j){
            sum+=mat[i][i];
        }
        else{
            sum+=mat[i][i]+mat[i][j];
        }
        i++;
        j--;
     } 
     return sum;
    }
}
     