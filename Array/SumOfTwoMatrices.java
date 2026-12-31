import java.util.*;

public class SumOfTwoMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] sum=new int[m][n];
        int[][] matrix1 = new int[m][n];
        int[][] matrix2 = new int[m][n];
        System.out.println("Enter a matrix1");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix1[i][j] = sc.nextInt();
            }
         }
        System.out.println("enter second matrix2");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[i][j]=matrix1[i][j]+matrix2[i][j];

    }
        }
        System.out.println("Sum of matrix is ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(sum[i][j]+" ");

            }
            System.out.println();

        }
    }
}
