import java.util.*;
public class LargeNumOfThree {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter x,y,z values");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int z=sc.nextInt();
        if(x>y&&x>z){
            System.out.println(x+" is a larger value");
        }
        else if (y>x&&y>z) {
            System.out.println(y+" is a larger value");
        }
        else if (z>x&&z>y) {
          System.out.println(z+" is a larger value");
        }
        else{
            System.out.println(" All values are not distinct");
        }
    }
}
