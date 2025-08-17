import java.util.HashMap;
import java.util.Map;

public class Frequency {
    public static void Frequency(int arr[]) {
        // 1. find max no from arr
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // create freq arr with length max+1;
        int[] freq = new int[max + 1];

        // find freq of each ele
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }

        // display the freq of each element
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println(i + "=>" + freq[i]);

            }

        }
    }

    // another way
    public static void freq(int arr[]) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr)
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        System.out.println(freq);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 2, 4, 5 };
        // Frequency(arr);
        freq(arr);

    }
}
