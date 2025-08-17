import java.util.Arrays;

public class MergeSortedArrays {
    public static int[] MergeSortedArrays(int a[], int b[]) {
        Arrays.sort(a); // Ensure sorted
        Arrays.sort(b);

        int n = a.length, m = b.length, i = 0, j = 0, k = 0;
        int[] merged = new int[n + m];

        while (i < n && j < m) {
            if (a[i] < b[j])
                merged[k++] = a[i++];
            else
                merged[k++] = b[j++];
        }
        while (i < n)
            merged[k++] = a[i++];
        while (j < m)
            merged[k++] = b[j++];

        return merged;
    }

    public static void main(String[] args) {
        int[] a = { 2, 4, 3 };
        int b[] = { 4, 5, 6 };
        int res[] = MergeSortedArrays(a, b);
        for (int i = 0; i < res.length; i++) {

            System.out.print(res[i] + " ");
        }
    }
}
