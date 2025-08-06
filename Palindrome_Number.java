class Palindrome_Number{
    public  boolean isPalindrome(int x){

        if(x<0){
            return false;
        }
        //x=121, 

        int n=x;
        int revNum =0;

        while(n>0){
            int d=n%10;
            revNum = revNum*10 +d;
            n=n/10;

        }
        if(revNum == x){
            return true;

        }else 
        
        return false; 
 
    }
}
