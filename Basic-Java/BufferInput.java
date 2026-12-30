import java.io.*;

public class BufferInput {
    public static void main(String[] args) throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Name");
        String name=br.readLine();
        System.out.println("Enter age");
          int age=Integer.parseInt(br.readLine());
        System.out.println("Name :"+name);
        System.out.println("age :"+age);
    }
}
