public class Firstnegative {
    public static void main(String[] anu) {
        int arr[] = {1, -4, -342, 7, -3, 8};
        int k = 3;

        for (int i = 0; i <= arr.length - k; i++) {
            int firstnegative = 0;

            for (int j = i; j < i + k; j++) {
                if (arr[j] < 0) {
                    firstnegative = arr[j];
                    break;
                }
            }

            System.out.println(firstnegative);
        }
    }
}