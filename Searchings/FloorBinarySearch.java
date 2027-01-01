public class FloorBinarySearch {
        public static void main(String[] args){
            int[] arr={2,3,4,5,6,7,9,10};
            int target=8;
            int ans=b_search(arr,target);
            System.out.println(ans);

        }
        static int b_search(int[] arr,int target){
            int  start=0;
            int  end=arr.length-1;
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
            return end;
            //start-1

        }
    }

//returning index
