public class SecondLarOfArr {
    public static void main(String[] args) {
        int[] arr = {1, 5, 2, 8, 3, 2};
        int max = 0;
        int max0=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max0 = max;
                max = arr[i];
            }
        }
        System.out.println("second large element of an array is "+max0);
    }
}
