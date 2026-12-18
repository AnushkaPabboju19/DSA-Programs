public class Armstrong{
    public static void main(String[]anu){
        int n=154,digit=0,sum=0;
        int temp=n;
        while(n>0){
            digit=n%10;
            sum=sum+digit*digit*digit;
            n=n/10;

        }
        if(sum==temp){
            System.out.println("armstrong");

        }
        else{
            System.out.println("not");
        }
    }
}