class Outerr{
    interface Innerr{
        void display();
    }
}
class Test implements Outerr.Innerr{
    public void display(){
        System.out.println(" Nested interface in class");

    }
}
public class NestedInterface {
    public static void main(String[] args){
        Outerr.Innerr oi=new Test();
        oi.display();
    }
}
