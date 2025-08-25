public class RegexMatch {
    public static boolean containsOnlyAlpha(String s) {
        return s.matches("^[A-Za-z]+");
    }
    
    public static boolean startWithLetterAndEndWithNumber(String s) {
        return s.matches("^[A-Za-z]\\w*\\d$");
    }
    
    public static boolean containsAtLeast3SuccessiveA(String s) {
    return s.matches("^\\w+A{3,}\\w+$");
    }
}