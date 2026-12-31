class Demo{
    void test(){
        System.out.println("no parameters");
    }
    void test(int i){
        System.out.println("one parameters");
    }
    void test(int i,int j){
        System.out.println("two parameters");

    }
}
public class Overloadingg {
    public static void main(String[] args){
        Demo d=new Demo();
        d.test();
        d.test(1);
        d.test(1,2);
    }
}
