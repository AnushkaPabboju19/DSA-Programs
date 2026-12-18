public class RemoveDuplicates {
    public static void main(String []anu){
        int arr[]={1,2,2,3,4,4,5};
        int index = 0;

for(int i = 1; i < arr.length; i++) {
    if(arr[i] != arr[index]) {
        index++;
        arr[index] = arr[i];
    }
}
for(int k=0;k<=index;k++){
System.out.println(arr[k]);
}
    }
}
