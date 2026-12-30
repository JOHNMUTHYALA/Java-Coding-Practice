import java.util.Scanner;

public class RectangleAreaPerimeter {
    public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter width");
        float width=sc.nextFloat();
        System.out.println("Enter height");
        float height=sc.nextFloat();
        float t=width+height;
        System.out.println("Perimeter = "+2*t);
        System.out.println("Area = "+ width*height);
    }
}
