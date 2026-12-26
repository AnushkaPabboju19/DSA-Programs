public class Slidingwindowsum {
     
    public static void main(String[] args) {

        int arr[] = {2, 4, 6, 8, 10, 12};
        int k = 3;

        for (int i = 0; i <= arr.length-k; i++) {

            int sum = arr[i] + arr[i+k-1];

            System.out.println(sum);
        }
    }
}