public class Nozeroes {
    public static void main(String[]anu){
int arr[]={0,1,2,0,0,9,0,4,0,2,1};
int count=0,k=3;
for(int i=0;i<k;i++){
    if(arr[i]==0){
        count++;
    }
}
    System.out.println(count);
for(int i=k;i<arr.length;i++){
    if(arr[i-k]==0){
        count--;
    }
    if(arr[i]==0){
        count++;
    }
    System.out.println(count);
}

}
}