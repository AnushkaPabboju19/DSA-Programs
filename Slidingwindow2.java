 public class Slidingwindow2{
    public static void main(String[]anu){

    
  
  int arr[]={2,5,4,3,7,6,8,1};
int k=3,sum=0,minsum=0;
for(int i=0;i<k;i++){
    sum=sum+arr[i];

}
minsum=sum;
for(int i=k;i<arr.length;i++){
    sum=sum-arr[i-k]+arr[i];
    minsum = Math.min(minsum, sum);
}
System.out.println(minsum);

    }
}
