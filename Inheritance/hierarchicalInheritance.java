class Job{
    Job(){
        System.out.print(" The job is ");
    }
}
class Government extends Job{
    Government()
    {
            System.out.println(" Government ");
}}
class Private extends Job{
    Private(){
            System.out.println("Private ");

}}
public class hierarchicalInheritance {
    public static void main(String[] args){
        Job g=new Government();
        Job p=new Private();
    }
}
