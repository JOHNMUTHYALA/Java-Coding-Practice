import java.util.regex.*;

public class PatternExample {
    public static void main(String[] args){
        System.out.println(Pattern.matches("john","johnmuthyala"));
        System.out.println(Pattern.matches("john[1-9]","john124s"));

    }
}
/*
--------methodss-------
compile(String regex): Compiles a regex.
matcher(CharSequence input): Creates a matcher to search a string.
matches(String regex, CharSequence input): Checks full-string match.
split(CharSequence input): Splits input based on the pattern
 */
