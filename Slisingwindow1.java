  public class Slisingwindow1{
    public static void main(String[]anu){

    
  
  int arr[]={2,5,4,3,7,6,8,1};
int k=3,sum=0,maxsum=0;
for(int i=0;i<k;i++){
    sum=sum+arr[i];

}
maxsum=sum;
for(int i=k;i<arr.length;i++){
    sum=sum-arr[i-k]+arr[i];
    maxsum = Math.max(maxsum, sum);
}
System.out.println(maxsum);

    }
}
