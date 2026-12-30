import java.util.Scanner;

public class AreaOfHexagon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side of hexagon");
        float side=sc.nextFloat();
        double area=2.598*side*side;
        System.out.println("Area of hexagon is  "+area);
    }
}
