public class TwoSum {
    public static void main(String[] args){
        int[] nums={1,2,3,4,5};
        int target=7;
        Solution s=new Solution();
       int[] result= s.twoSum(nums,target);
       System.out.println(result[0]+" "+result[1]);
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int sum=nums[left]+nums[right];
            if(sum==target){
                return new int[] {left,right};
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }

        }
        return new int[] {};
    }
}
