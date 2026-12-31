class Maths{
    static int multiply(int a,int b){
        return a*b;
    }
    static double multiply(double c,double d){
        return c*d;
    }
}

public class Overloading {
    public static void main(String[] args){
        System.out.println(Maths.multiply(3,4));
        System.out.println(Maths.multiply(3.4,4.5));

    }
}
