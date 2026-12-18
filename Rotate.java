class Rotate{
    public static void main(String[]anu){
        int arr[]={1,2,3,4,5};
         int temp=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
           
           
                arr[i]=arr[i+1];
               
                
            }
            

             arr[0]=temp;
            
        
        for(int k=0;k<arr.length;k++){
            System.out.println(arr[k]);
        }
    }
}