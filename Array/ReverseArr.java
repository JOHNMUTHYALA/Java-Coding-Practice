public class ReverseArr {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        int[] ar=new int[arr.length];
        int j=0;
        for(int i=arr.length-1;i>=0;i--){
             ar[j]=arr[i];
             j++;
        }
        for(int i=0;i<ar.length;i++){
            System.out.print(ar[i]+" ");
        }
    }
}
