public class Sumk {
    public static void main (String[]anu){
        int arr[] = {2,4,3,5,1};

        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
    }
    
}
