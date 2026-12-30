import java.util.*;

class Person{
    private String name;
    public void  setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
public class PrivateExample {
    public static void main(String[] args){
        Person p=new Person();
        p.setName("john");
        System.out.println(p.getName());
    }

 }
