public class StaticMethod {
    public static void main(String[] args){
        System.out.println("Main block");
        display();
    }
    static void display()
    {
        System.out.println("This is static block");
    }

}
