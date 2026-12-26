public class Kadanes1{
    public static void main(String[]anu){
       int arr[] = {2, -1, 3, -2, 4, -5};
        int currentsum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            currentsum=currentsum+arr[i];
            maxsum=Math.max(currentsum,maxsum);
            if(currentsum<0){
                currentsum=0;
            }
        }
        System.out.println(maxsum);
    }
}