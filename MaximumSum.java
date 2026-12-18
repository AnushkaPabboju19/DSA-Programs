public class MaximumSum {
    public static void main(String[]anu){
        int arr[]={1,-5,7,3,-2,9};
        int sum=0;
        int k=3;
        for(int i=0;i<k;i++){
            sum+=arr[i];

        }
        int min=sum;
        for(int i=k;i<arr.length;i++){
            sum=sum+arr[i]-arr[i-k];
        
        if(sum<min){
            min=sum;
        }
    }
        System.out.println(min);
    }
    
}
