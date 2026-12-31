public class ClassStackExample {
    public static void D(){
        System.out.println("method in D");
    }
    public static void C(){
        System.out.println("method in C");
    }
    public static void B(){
        C();
        System.out.println("method in B");

    }
    public static void A(){
        B();
        System.out.println("method in A");

    }
    public static void main(String[] args){
        A();
        D();
    }
}
