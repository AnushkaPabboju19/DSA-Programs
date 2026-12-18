
public class Right {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5, 6};

        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {

            int leftsum = 0;
            int rightsum = 0;

            if (i > 0) {
                leftsum = prefix[i - 1];
            }

            rightsum = prefix[arr.length - 1] - prefix[i];

            System.out.println("Left sum: " + leftsum);
            System.out.println("Right sum: " + rightsum);
        }
    }
}
