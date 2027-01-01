public class EleInInfinteArray {
   public  static void main(String[] args) {
       int[] arr={1,2,3,4,5,6,7,8,9,10,13,15,17,19,25,28,30,33,35,};
       int target=17;
       System.out.println(ans(arr,target));

    }
    static int ans(int[] arr,int target){
       int start=0;
       int end=1;
       int temp=0;
       while(target>arr[end]){
           int newStart=end+1;
           end=end+(end-start+1)*2;
           start=temp;
       }
       return b_search(arr,target,start,end);
    }
    static int b_search(int[] arr,int target,int start,int end){
        while(start<=end){
            int  mid=start+(end-start)/2;
            if (arr[mid]==target) {
                return mid;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;

    }
}
