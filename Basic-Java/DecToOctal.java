import java.util.Scanner;

public class DecToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  decimal number");
        int dec = sc.nextInt();
        int[] octal = new int[20];
        int i = 0;
        while (dec > 0) {
            octal[i] = dec % 8;
            dec = dec / 8;
            i++;
        }
        for (int j = i - 1; j >= 0; j--) {
            System.out.print(octal[j]);
        }
    }
}
