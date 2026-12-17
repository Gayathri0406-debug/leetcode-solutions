class Solution {
    public double average(int[] salary) {
        int max=salary[0];
        int min=salary[0];
        int sum=0;
        int count =0;
        for(int i=0;i<salary.length;i++){
            if(salary[i]>max){
                max=salary[i];

            }
            if(salary[i]<min){
                min=salary[i];
            }
        }
        for(int i:salary){
            if(i==max||i==min){
                count++;
            } else{
                sum+=i;
            }
        }
        double average=(double)sum/(salary.length-count);
        return average;
    }}
        