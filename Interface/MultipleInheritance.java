interface Add{
    int add(int a,int b);
}
interface Sub{
    int sub(int a,int b);
}
class Cal implements Add,Sub{
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
}
public class MultipleInheritance {
    public static void main(String[] args){
        Cal c=new Cal();
        System.out.println("Addition is "+c.add(5,4));
        System.out.println("Subtraction is "+c.sub(30,20));

    }
}
