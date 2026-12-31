public class Lenova implements Laptop{
    public static void main(String[] args) {
        Lenova l=new Lenova();
        l.copy();
        l.cut();
        l.keyboard();
        l.paste();


    }

    public void copy(){
        System.out.println("lenova copy");

    }
    public void paste(){
        System.out.println("lenova paste");

    }
    public void cut(){
        System.out.println("lenova cut");

    }
    public void keyboard(){
        System.out.println("lenova keyboard");

    }
}
/*
@lenova
@laptop
 */
