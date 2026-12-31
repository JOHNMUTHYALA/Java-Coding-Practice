public class CountEandOinArr {
    public static void main(String[] args) {
        int[] arr = {1, 5, 2, 8, 3, 2};
        int Ecount = 0;
        int Ocount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2== 0) {
                Ecount++;
            } else {
                Ocount++;
            }
        }
        System.out.println("Even count = " + Ecount);
        System.out.println("odd count = " + Ocount);

    }
}
