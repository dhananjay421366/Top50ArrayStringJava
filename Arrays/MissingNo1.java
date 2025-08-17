public class MissingNo1 {
    public static int missingNo(int arr[], int n) {
        int expected = (n * (n + 1)) / 2;
        int actual = 0;
        for (int i = 0; i < arr.length; i++) {
            actual += arr[i];
        }
        return expected - actual;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 5 }, n = 5;
        System.out.println(missingNo(arr, n));
    }
}
