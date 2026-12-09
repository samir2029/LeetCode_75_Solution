class Solution {
    public int findPeakElement(int[] nums) {

    int numsSize=nums.length;
    int i=0;
    int j=numsSize-1;
    int max=-2147483648;
    int index=0;


    if(i==j){
        return i;
    }

    while(i<=j){

        if(nums[i]>=max){
            max=nums[i];
            index=i;
        }

        if(nums[j]>=max){
            max=nums[j];
            index=j;
        }

        i++;
        j--;
    }


    return index;
    
}
        
}