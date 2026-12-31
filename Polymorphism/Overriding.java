class Parent{
    void print(){
        System.out.println("parent class");
    }
}
class Subclass1 extends Parent{
    void print(){
        System.out.println("Subclasss1");
    }
}
class Subclass2 extends Parent{
    void print(){
        System.out.println("Subclass2");
    }
}
public class Overriding {
    public static void main(String[] args){
        Parent p1=new Subclass1();
        Parent p2=new Subclass2();
        Parent p3=new Parent();
         p1.print();
         p2.print();
         p3.print();

    }
}
