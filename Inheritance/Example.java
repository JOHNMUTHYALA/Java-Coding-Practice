class Animal{
    void sound(){
        System.out.println("Animals makes a sound");
    }
}
class Cow extends Animal{
    void sound(){
        System.out.println("cow moos");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("cat meows");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
public class Example {
    public static void main(String[] args){
        Animal c=new Cat();
        Animal d=new Dog();
        Animal c1=new Cow();
        Animal a=new Animal();
        a.sound();
        c.sound();
        d.sound();
        c1.sound();
    }
}
