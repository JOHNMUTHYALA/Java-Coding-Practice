public class ElementsOfEvenPlaces {
    public static void main(String[] args) {
        int[] arr = {1, 5, 2, 8, 3, 2};
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }

    }
}
