import java.util.Scanner;

public class CirclesAreaPerimeter {
    public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter radius");
        float radius=sc.nextFloat();
        System.out.println("Perimeter = "+2*3.14*radius);
        System.out.println("Area = "+ 3.14*radius*radius);
    }
}
