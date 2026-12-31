interface Animal{
    void sounds();
    void eats();
}
class Dog implements Animal{
    public void sounds(){
        System.out.println("Dog barks");
    }
    public void eats(){
        System.out.println("Dog eats food");
    }
}
public class Example {
    public static void main(String[] args){
        Dog d=new Dog();
        d.sounds();
        d.eats();
    }
}
