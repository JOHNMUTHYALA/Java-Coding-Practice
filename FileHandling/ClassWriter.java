import java.io.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;

public class ClassWriter {
    public static void main(String[] args) {
        try {
            Writer w = new FileWriter("example1.txt");
            w.write("hello,world");
            w.close();
            System.out.println("message writtten");
        } catch (IOException e) {
            System.out.println(" An error occured  " + e.getMessage());
        }

    }
}
