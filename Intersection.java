public class Intersection {
    public static void main(String[]anu){
        int arr1[]={1,2,3,4,5};
        int arr2[]={4,5,6,7,8};
        int result[]=new int[arr1.length+arr2.length];
        int index=0;;
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j]){
                    result[index]=arr1[i];
                    index++;
                }
            }
        }
        for(int i=0;i<index;i++){
            System.out.println(result[i]);
        }
        
    }
    
}
