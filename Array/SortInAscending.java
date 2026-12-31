public class SortInAscending {
    public static void main(String[] args){
        int[] arr={1,8,3,9,5,2,6};
        int[] sorted=new int[arr.length];
        int max=arr[0];

        int n=arr.length;
        while(n>0){
            for(int i=1;i<n;i++) {
                if (max<arr[i]) {
                    sorted[n-1] = arr[i];
                }
                n--;
            }
        }
        System.out.println(sorted);


    }
}
