class Solution {
    public boolean isSubsequence(String s, String t) {

        int s1=s.length();
        int t1=t.length();
        int k=0;
        int count=0;
        int i=0;

        if(s1==0){
        return true;
     }

     else if(t1==0)
     return false;


        while(i!=t1 && k!=s1){

            if(s.charAt(k)==t.charAt(i)){
                k++;
                count++;
                i++;
            }

            else
             i++;
        }


     if(count==0){ 
        return false;
        }

        else if(count==s1){ 
        return true;
         }

        else{
        return false;
        }
        
    }
}