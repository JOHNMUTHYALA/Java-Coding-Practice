public class FirstLastPosOfTarget {
    public static void main(String[] args){

    }
    public int[] searchRange(int[] nums,int target){
        int[] ans={-1,-1};
        int start=b_search(nums,target,true);
        int end=b_search(nums,target,false);
        ans[0]=start;
        ans[1]=end;

        return ans;
    }
    static int b_search(int[] arr,int target,boolean findStartIndex){
       int ans=-1;
        int  start=0;
        int  end=arr.length-1;
        while(start<=end){
            int  mid=start+(end-start)/2;
            if (arr[mid]>target) {
                end= mid-1;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                ans=mid;
                if(findStartIndex){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }
        return ans;

    }
}
