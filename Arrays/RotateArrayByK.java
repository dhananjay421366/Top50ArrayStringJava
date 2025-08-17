
public class RotateArrayByK {
    public static int[] RotateArrayByK(int arr[], int k) {
        int n = arr.length;
        k = k % n;
        int[] res = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            res[(i + k) % n] = arr[i];
        }
        return res;

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        int[] res = RotateArrayByK(arr, 1);

        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

    }
}
