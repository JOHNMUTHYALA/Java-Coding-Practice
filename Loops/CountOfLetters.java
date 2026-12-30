public class CountOfLetters {
    public static void  main(String[] args){
        String s="ern%#@re3r32332j3 nuj35&%$332 nni5";
        int letter=0;
        int space=0;
        int numbers=0;
        int others=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='a'&& c<='z' || c>='A'&& c<='Z'){
                letter++;
            } else if (c>='0' && c<='9') {
                numbers++;
            }
            else if(c == ' '){
                space++;
            }
            else{
                others++;
            }
        }
        System.out.println("letters="+letter);
        System.out.println("space="+space);
        System.out.println("numbers="+numbers);
        System.out.println("other="+others);
    }
}
