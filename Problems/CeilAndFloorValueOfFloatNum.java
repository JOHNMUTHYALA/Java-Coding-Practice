import java.util.*;

public class CeilAndFloorValueOfFloatNum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter float value");
        float x=sc.nextFloat();
        System.out.println("Ceil value is "+Math.ceil(x));
        System.out.println("Actual value is "+x);
        System.out.println("Floor value is "+Math.floor(x));

    }
}
