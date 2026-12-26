public class Oddcount{
    public static void main(String[]anu){
        int arr[]={1,9,5,3,2,1,5,4};
        int count=0,k=3;
        for(int i=0;i<k;i++){
            if(arr[i]%2!=0){
                count++;
            }
        }
            System.out.println(count);
            for(int i=k;i<=arr.length;i++){
if(arr[i-k]%2!=0){
    count--;
}
if(arr[i]%2!=0){
    count++;
}
System.out.println(count);
            }
        
    }
}