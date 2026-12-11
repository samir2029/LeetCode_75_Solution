class Solution {
    public double findMaxAverage(int[] nums, int k) {

    int i=0, j=0;
    double k1=k;
    double num=-10000;
    double sum=0;
    double avg;
    int numsSize=nums.length;

    while(j!=numsSize){

        sum=sum+nums[j];

        if( (j-i)==k-1){

            avg=sum/k1;

            if(num<avg){
                num=avg;
            }

            sum=sum-nums[i];
            i++;
        }

        j++;

        }

        return num;

    }
        
    }
