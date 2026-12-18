public class Count1 {
    public static void main(String[]anu){
     int   n=1345;
    int  count=0,digit=0;
    while(n!=0){
        digit=n%10;
        count++;
        n=n/10;

    }
    System.out.println(count);


    }
    
}
