public class StringReplace {
    public static String replace(String s, char target, char replacement) {
        // your code here
        String res = "";
        for (char character : s.toCharArray()) {
            // System.out.println(character);
            if (character == target) {
                res += replacement;
            } else {
                res += character;
            }
        }
        return res;
    }

    public static String replace(String s, String target, String replacement) {
        // your code here
        String res = "";
        for (char character : s.toCharArray()) {
            // System.out.println(character);
            if (Character.toString(character) == target) {
                res += replacement;
            } else {
                res += character;
            }
        }
        return res;
    }
}