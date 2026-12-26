public class Greater5 {
    public static void main(String[]anu){
int arr[]={1,4,3,6,7,7,89,3};
int count=0,k=3;
for(int i=0;i<k;i++){
    if(arr[i]>5){
        count++;
    }
}
    System.out.println(count);
for(int i=k;i<arr.length;i++){
    if(arr[i-k]>5){
        count--;
    }
    if(arr[i]>5){
        count++;
    }
    System.out.println(count);
}

    }
    
}
