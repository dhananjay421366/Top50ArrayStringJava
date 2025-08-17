public class FrequencyElements {
    public static void FrequencyElements(int arr[]) {
        // find max num to create freq arr with max+1;
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        // create freq arr with length max+1;
        int[] freq = new int[max + 1];

        // find freq of each ele;
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        // print the freq
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " -> " + freq[i]);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 2, 3, 4, 5, 5 };
        FrequencyElements(arr);

    }
}
