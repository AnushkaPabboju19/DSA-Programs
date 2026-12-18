public class Countevenodd {
    public static void main(String[]anu){
        int arr[]={1,43,23,54,65,66,88,76,9};
      int  count1=0;
      int  count2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count1++;
            }
            else{
                count2++;
            }

        }
        System.out.println(" no of even are    "+count1);
          System.out.println(" no of odd are    "+count2);
    }
    
    
}
