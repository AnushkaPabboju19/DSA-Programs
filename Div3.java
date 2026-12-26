public class Div3 {
    public static void main(String[]anu){
        int arr[]={1,3,4,6,7,8,3,4,9,24};
        int count=0,k=3;
        for(int i=0;i<k;i++){
            if(arr[i]%3==0){
                count++;
            }


        }
        System.out.println(count);
        for(int i=k;i<arr.length;i++){
            if(arr[i-k]%3==0){
                count--;
            }
            if(arr[i]%3==0){
count++;
            }
            System.out.println(count);
        }
        
    }

    
}
