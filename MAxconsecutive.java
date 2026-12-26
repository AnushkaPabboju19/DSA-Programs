public class MAxconsecutive {
    public static void main(String[] args) {
        int arr[] = {3, 8, 2, 5, 7, 4};

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                System.out.println(arr[i + 1]);
            } else {
                System.out.println(arr[i]);
            }
        }
    }
}