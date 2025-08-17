import java.util.Arrays;
public class RemoveDuplicates {
    public static int[] removeDuplicates(int arr[]) {
        if (arr.length == 0)
            return arr;
        int index = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1])
                arr[index++] = arr[i];
        }
        return Arrays.copyOf(arr, index);
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int[] RemoveDuplicates(int arr[]) {
        if (arr.length == 0)
            return arr;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    for (int k = j; k < n - 1; k++) {
                        arr[k] = arr[k + 1];
                    }
                    n--;
                    j--;
                }
            }
        }
        return Arrays.copyOf(arr, n);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 2, 3, 4, 5, 6, 7 };
        int res[] = RemoveDuplicates(arr);
        printArr(res);
    }
}
