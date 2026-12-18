public class Prefixindex{
    public static void main(String[]anu){
        int arr[]={1,2,3,4,5};
        int arr1[]=new int[arr.length];
        
            arr1[0]=arr[0];
            for(int i=1;i<arr.length;i++){
            arr1[i]=arr[i]+arr1[i-1];

        
        System.out.println(arr1[i]);
        }
    }
}