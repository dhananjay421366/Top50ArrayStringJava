
public class SumOfAllElements {
    public static int SumOfAllElements(int arr[]) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        System.out.println(SumOfAllElements(arr));

    }
}
