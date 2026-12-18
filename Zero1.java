public class Zero1 {
    public static void main(String[]anu){
        int arr[]={1,2,0,5,0,3,0};
        int arr1[]=new int[arr.length];
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr1[i]=arr[i];
                i++;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                arr1[i]=arr[i];
                i++;
            }
        }
        for( int k=0;k<arr1.length;k++){
            System.out.println(arr1[k]);
        }
    }
    
}
