
public class Averageslide {
    public static void main(String[] anu) {

        int arr[] = {1, 2, 3, 4, 5, 8, 7};
        int sum = 0, k = 3;
        double average;

        
        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        average = (double) sum / k;
        System.out.println(average);

        
        for (int i = k; i < arr.length; i++) {

            sum = sum + arr[i] - arr[i-k];

            average = (double) sum / k;

            System.out.println(average);
        }
    }
}
