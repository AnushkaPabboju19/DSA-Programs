public class SecondLargest {
    public static void main(String[]anu){
        int []arr={13,45,65,42,23};
        int largest=arr[0];
        int secondlargest=arr[1];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                
                secondlargest=largest;
                largest=arr[i];
            
        }
       else if(arr[i]>secondlargest){
            secondlargest=arr[i];

        }

    }
    System.out.println(secondlargest);
    System.out.println(largest);
}
}
