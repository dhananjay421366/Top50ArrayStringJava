import java.util.HashMap;
import java.util.Map;

public class RepedtedNo {
    public static void RepedtedNo(int arr[]) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr)
            freq.put(num, freq.getOrDefault(num, 0) + 1);

        System.out.println(freq);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 4 };
        RepedtedNo(arr);

    }
}
