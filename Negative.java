public class Negative {
    public static void main(String[] args) {

        int arr[] = {1, -2, 3, -4, 5, -6};
        int result[] = new int[arr.length];

        int index = 0;

        // First negative numbers
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                result[index] = arr[i];
                index++;
            }
        }

        // Then positive numbers
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                result[index] = arr[i];
                index++;
            }
        }

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }
}