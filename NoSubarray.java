
import java.util.*;

public class NoSubarray {
    public static void main(String[] args) {

        int arr[] = {1, 2, 1, 2};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum = prefixSum + arr[i];

            int remaining = prefixSum - k;

            if (map.containsKey(remaining)) {
                count = count + map.get(remaining);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Count of subarrays: " + count);
    }
}