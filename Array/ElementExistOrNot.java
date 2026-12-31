public class ElementExistOrNot {
    public static void main(String[] args){
            int[] arr = {1, 5, 2, 8, 3, 2};
            int key=8;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i]==key) {
                    System.out.println("Element exist");
                }
            }

    }
}
