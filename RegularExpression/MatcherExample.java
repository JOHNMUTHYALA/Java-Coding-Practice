import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatcherExample {
    public static void main(String[] args){
        Pattern p= Pattern.compile("john");
        Matcher m=p.matcher("muthyalajohn");
        while(m.find())
        System.out.print("Pattern found from "+m.start()+" to "+m.end());
    }
}
/*
find(): Searches for pattern occurrences.
start() / end(): Returns start and end indices of a match.
group() / groupCount(): Retrieves matched subsequences.
matches(): Checks if the entire input matches the pattern.
 */
