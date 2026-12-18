class Solution {
    public int[] productExceptSelf(int[] nums) {

        int last=nums.length;
        int i=0, j=1, m=0, product=1;
        int z=0;

        int []output = new int[last];

        while(i!=last){

            if(nums[i]==0){
                product=1;
                z=1;
                break;
            }
            
            product=product * nums[i];
            i++;
        }

        i=0; 
        while(i!=last && z!=1){
            
            output[m]=product/nums[i];
            m++;
            i++;
        }


         while(i!=last && z!=0){

            if(j==last){
                j=0;
            }

            if(i==j){
                i++;
                j=i+1;
                output[m]=product;
                m++;
                product=1;
            }

            if(j>=last){
                j=0;
            }

            product = product * nums[j];
            j++;

        }
        return output;   
    }
}