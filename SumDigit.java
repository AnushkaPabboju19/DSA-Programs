public class SumDigit{
    public static void main(String[]nu){
        int n=245,sum=0;
        
        while(n>0){     
            int rev=n%10;
            sum=sum+rev;
            n=n/10;
        }
        System.out.println(sum);
    }
}