import java.io.*;
public class ClassReader {
    public static void main(String[] args){
        try{
            Reader r=new FileReader("example1.txt");
            int data=r.read();
            while(data!=-1){
                System.out.println((char)data);
                data=r.read();
            }
            r.close();
        }
        catch(Exception ex){
            System.out.println(" An error occured  "+ex.getMessage());
        }
    }
}
