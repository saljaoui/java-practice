public class StringContains {
    public static boolean isStringContainedIn(String subString, String s) {
        // your code here
        if (s == null) {
            return false;
        } else if (subString == null) {
            return false;
        } else {
            return s.contains(subString);
        }
    }
}