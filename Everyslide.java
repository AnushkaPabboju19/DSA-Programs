
        public class Everyslide {
    public static void main(String[] anu) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int sum = 0;
        int k = 3;

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        System.out.println(sum);

        for (int i = k; i < arr.length; i++) {
            sum = sum + arr[i] - arr[i-k];
            System.out.println(sum);
        }
    }
}
