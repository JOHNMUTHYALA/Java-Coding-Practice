interface zeroparameter{
    void display();
}
public class lambdaZeroParameters {
    public static void main(String[] args){
        zeroparameter zepara=()->System.out.println("This is zero Parameter");
        zepara.display();
    }
}
