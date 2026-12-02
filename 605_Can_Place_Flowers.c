bool canPlaceFlowers(int* flowerbed, int flowerbedSize, int n) {

    int count=0, i=0;

    if(flowerbedSize==1 && flowerbed[0]==0 && n==1)
    return true;

    else if(flowerbedSize==1 && flowerbed[0]==0 && n==0)
    return true;

   else if(flowerbedSize==1 && flowerbed[0]==1 && n==1)
    return false;

    else if(flowerbedSize==1 && flowerbed[0]==1 && n==0)
    return true;

    else if((i==0) && (flowerbed[0]==0) && (flowerbed[1]==0)){
            flowerbed[0]=1;
            count++;
            i++;   
        }


    while(i<flowerbedSize){


        if(i==(flowerbedSize-1)  &&  (flowerbed[i]==1) ){
            break;
        }

            else if(i==(flowerbedSize-1) && flowerbed[i]==0 && flowerbed[i-1]==0){
            count++;
            break;
        }


        else if(i==(flowerbedSize-1) &&flowerbed[i]==0 && flowerbed[i-1]==1){
            i++;
        }

        else if(i>0 &&  flowerbed[i]==0 && flowerbed[i-1]==0 && flowerbed[i+1]==0){
            flowerbed[i]=1;
            count++;
            i++;
        }


        else{ 
        i++;
        }
        
    }

    if(count>=n)
    return true;

    else
    return false;

}
        
    