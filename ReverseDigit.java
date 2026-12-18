public class ReverseDigit {
    public static void main(String[]anu){
         int n=245,rev=0;
        
        while(n>0){     
            int digit=n%10;
           rev=rev*10+digit;
            n=n/10;
    }
    System.out.println(rev);
}
    
}
