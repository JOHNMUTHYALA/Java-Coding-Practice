import java.util.*;

public class InputArray {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter size");
       int n=sc.nextInt();
       int[] nums=new int[n];
       for(int i=0;i<n;i++){
           nums[i]=sc.nextInt();
       }
        for(int j=0;j<n;j++){
            System.out.print(nums[j]+" ");
        }
    }
}
