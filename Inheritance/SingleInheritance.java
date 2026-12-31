class Vehicle{
    Vehicle(){
        System.out.println("This is a Vehicle");
    }
}
class Car extends Vehicle{
    Car(){
        System.out.println("This vehicle is a car");
    }
}
public class SingleInheritance {
    public static void main(String[] args){
        Car c=new Car();
     }
}
