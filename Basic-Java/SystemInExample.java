import java.io.IOException;
public class SystemInExample {
    public static void main(String[] args) throws IOException{
        System.out.println("Enter any character");
        int data=System.in.read();
        System.out.println("enter character "+(char)data);
        System.out.println("ASCII :"+data);
    }
}
