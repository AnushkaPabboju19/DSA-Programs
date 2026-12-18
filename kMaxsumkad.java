public class kMaxsumkad {
    public static void main(String[]anu){
        int arr[]={1,-2,4,3,5,6,-65,3,5};
        int maxsum=arr[0];
        int currentsum=arr[0];
        for(int i=0;i<arr.length;i++){
            currentsum=currentsum+arr[i];
            if(currentsum<0){
                currentsum=0;


            }
            maxsum=Math.max(currentsum,maxsum);
        }
        System.out.println(maxsum);
    }
    
}
