class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {

        int spellsSize=spells.length;
        int potionsSize=potions.length;

        int  [] pairs= new int[spellsSize];
        int i=0, j=0, m=0;
        int temp=0;
        
         Arrays.sort(potions);

        double  value;
        int mid;
        int less=0;
        int yes=0;
        
        for(int g=0; g<spellsSize; g++){
            
            value=((1.0* success) / spells[g]);
            double result = Math.ceil(value);
            
            i=0;
            j=potionsSize-1;
            
            while(i<=j){
                
                mid = (i+j)/ 2;
                
                if(potions[mid] >= result ){
                    less=mid;
                    yes=5;
                    j=mid-1;
                    
                    }
                    
                    else{
                        i=mid+1;
                    }
            }
            
            if(yes==0){
                pairs[m]=0;
                m++;
                yes=0;
                }
                
                else if(yes==5){
                    pairs[m]=potionsSize-less;
                    m++;
                    yes=0;
                    
                    }
                    
                    }
                    
                    return pairs;
    }
}