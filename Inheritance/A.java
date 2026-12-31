class A{
    int i,j;
    void showIJ(){
    System.out.println("i = " +i);
    System.out.println("j = " +j);
}
}
class B extends A {
    int k;

    void showK() {
    System.out.println("k = " +k);
}
    void sum(){
        System.out.println("sum = " +(i+j+k));
    }
}
public class DemoInheritance {
    public static void main(String[] args){
        B b=new B();
        b.i=10;
        b.j=20;
        b.k=30;
        b.showIJ();
        b.showK();
        b.sum();
    }
}
