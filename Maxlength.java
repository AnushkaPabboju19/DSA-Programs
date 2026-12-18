
import java.util.*;

public class Maxlength {
    public static void main(String[] args) {

        int arr[] = {1, 2, 1, 0,3};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int prefixSum = 0;
        int maxlength=0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum = prefixSum + arr[i];

            int remaining = prefixSum - k;

            if (map.containsKey(remaining)) {
                length = current index + map.get(remaining);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Count of subarrays: " + count);
    }
}
