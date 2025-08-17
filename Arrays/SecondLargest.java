public class SecondLargest {
    public static int secondLargest(int arr[]) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num > second && num != largest) {
                second = num;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 7, 5, 8 };
        System.out.print(secondLargest(arr));

    }
}
