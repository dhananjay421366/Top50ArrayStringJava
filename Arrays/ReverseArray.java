package Arrays;
public class ReverseArray {

    public static int[] reverseArray(int arr[]) {

        int start = 0, end = arr.length - 1;
        while (start <= end) {
            // swap the elements
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int arr[] = { 6, 4, 5 };
        // System.out.println(reverseArray(arr));
    }
}