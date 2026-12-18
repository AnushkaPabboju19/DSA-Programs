public class Palindrome {
    
public static void main(String[]anu){
         int n=121,rev=0;
         int temp=n;
        
        while(n>0){     
            int digit=n%10;
           rev=rev*10+digit;
            n=n/10;
    }
   

 if(temp==rev){
        System.out.println("p");
    }
    else{
        System.out.println("y");
    }
}
}
