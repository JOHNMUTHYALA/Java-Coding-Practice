public class DifferenceOfSum {
    public static void main(String[] args) {
        int[] nums = {1, 15, 6, 3};
        Solutions s1 = new Solutions();
        int result = s1.differenceOfSum(nums);
        System.out.println(result);
    }
}
class Solutions {
    public int differenceOfSum(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < nums.length; i++) {
            sum2 += nums[i];
            int temp = nums[i];
            while (temp > 0) {
                int rem = temp % 10;
                sum1 += rem;
                temp /= 10;
            }
        }
        return sum2 - sum1;
    }
}
