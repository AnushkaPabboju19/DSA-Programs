public class Rangesum {
    public static void main(String[]anu){
        int arr[]={1,2,3,4,5};
        int range=0;
       int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
            range=prefix[3]-prefix[0];
            System.out.println(range);
    }
    
}
