class Vehiclee{
    Vehiclee(){
        System.out.println("This is a Vehicle");
    }
}
class FourWheeler extends Vehiclee{
    FourWheeler(){
        System.out.println("4 wheeler vehicle");
    }
}
class Cars extends FourWheeler{
    Cars(){
        System.out.println("This 4 wheeler is a car");
    }

}
public class MultipleInheritance {
    public static void main(String[] args){

        Cars c=new Cars();
    }

}
// multi level

