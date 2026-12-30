public class CaseCheckChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter character");
        char ch = sc.next().trim().charAt(0);
        if(ch>='a'&& ch<='z'){
            System.out.println("lowercase");
    }
        else if(ch>='A'&&ch<='Z'){
            System.out.println("uppercase");
        }
        else{
            System.out.println("Invalid  Character");
        }
    }
}
