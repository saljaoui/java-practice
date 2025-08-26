import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexReplace {
 
public static String removeUnits(String s) {
        Pattern p = Pattern.compile("\\d+cm( |$)|\\d+€( |$)");
        Matcher m = p.matcher(s);
        if (m.find()) {
            return s.replaceAll("cm|€", "");
        } else {
            return s;
        }
    }

public static String obfuscateEmail(String s) {
    StringBuilder res = new StringBuilder();

    String[] split = s.split("@");
    String username = split[0];
    
    if (username.length() < 3) {
        res.append(username);
    } else if (username.matches(".*[-._].*")) {
        boolean firs = true;
        for (int i = 0; i < username.length(); i++) {
                char c = username.charAt(i);
                if (c == '-' || c == '.' || c == '_') {
                    res.append(c);
                    firs = false;
                } else if (firs) {
                    res.append(c);
                } else {
                    res.append('*');
                }
            }
    } else {

        res.append(username.charAt(0));
        res.append(username.charAt(1));
        res.append(username.charAt(2));
        res.append(add(username.length()-3));
    }
    
    res.append("@");

    String[] doman = split[1].split("\\.");
    if (doman.length == 2 ) {
        res.append(add(doman[0].length()));
        res.append(".");
        if (doman[1].matches("[com|org|net]+")) {
            res.append(doman[1]);
        } else {
        res.append(add(doman[1].length()));
        }
    } else if (doman.length == 3) {
        res.append(add(doman[0].length()));
        res.append(".");
        res.append(doman[1]);
        res.append(".");
        res.append(add(doman[2].length()));
        



    } else {
    // res.append(split[1]);
    }


    
    return res.toString();
}

private static String add(int n) {
    String res = "";
    for (int i = 0; i < n; i++) {
        res += "*";
    }
    return res;
}
}