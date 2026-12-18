public class Average {
     
    public static void main(String[] anu) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int sum = 0;
        int k = 3;
        int  average=0;
         

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
             average=sum/k;
        }

        System.out.println(average);

        for (int i = k; i < arr.length; i++) {
            sum = sum + arr[i] - arr[i-k];
 average=sum/k;
            System.out.println(average);
        }
    }
}

    

