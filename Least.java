public class Least {
    public static void main(String []anu){
        int[]arr={1,0,3,4,0,5};
        
            for(int i=0;i<arr.length-1;i++){
                if(arr[i]==0){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        
        for(int j=0;j<arr.length;j++){
            System.out.println(arr[j]);
        }
    }
    
}
