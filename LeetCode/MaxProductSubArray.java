import java.util.Scanner;
public class MaxProductSubArray {
    public int maxProduct(int[] nums) {
        int maxi = Integer.MIN_VALUE;
        int mul = 1;
        for (int i = 0; i < nums.length; i++) {
            mul = mul * nums[i];
            maxi = Math.max(maxi, mul);
            if (mul == 0) {
                mul = 1;
            }
        }
        mul = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            mul = mul * nums[i];
            maxi = Math.max(maxi, mul);
            if (mul == 0) {
                mul = 1;
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        MaxProductSubArray obj = new MaxProductSubArray();
        int result = obj.maxProduct(nums);
        System.out.println("Maximum Product = " + result);
        sc.close();
    }
}
