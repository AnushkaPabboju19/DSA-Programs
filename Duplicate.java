public class Duplicate {
    public static void main(String[]anu){
        int []arr={1,2,4,7,2,4};
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }
            }
        }
        for(int k=0;k<arr.length-1;k++){
            if(arr[k]==arr[k+1]){
                arr[k]=duplicate;
            }
        }
        System.out.println(duplicate);
        
    }
}
