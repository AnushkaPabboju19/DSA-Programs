public class Kadanes2{
    public static void main(String[]anu){
       int arr[] = {2, -1, 3, -2, 4, -5};
        int currentsum=0;
        int minsum=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            currentsum=currentsum+arr[i];
            minsum=Math.min(currentsum,minsum);
            if(currentsum>0){
                currentsum=0;
            }
        }
        System.out.println(minsum);
    }
}