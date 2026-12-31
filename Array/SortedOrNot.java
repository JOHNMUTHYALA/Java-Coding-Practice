public class SortedOrNot {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,8,7};
        for(int i=0;i<arr.length;i++){
            if(arr[i]>arr[i+1]){
                System.out.println("array not sortd");
                break;
            }
        }
    }
}
