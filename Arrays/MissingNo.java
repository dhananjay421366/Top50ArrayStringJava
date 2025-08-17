public class MissingNo {
    public static int MissingNo(int arr[], int n) {
        int expected = (n * (n + 1)) / 2;
        int actual = 0;
        for(int i = 0 ;i<arr.length;i++){
            actual +=arr[i];
        }
        return expected - actual;

    }

    public static void main(String[] args) {
        int arr[] = {1,2,4};
        int n = 4;
           System.out.print(MissingNo(arr, n));
    }
}