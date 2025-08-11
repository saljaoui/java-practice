public class Palindrome {
    public static boolean isPalindrome(String s) {
        // your code here

        if (s == null){
            return false;
        }
        System.out.println(s);
        System.out.println(s.length());

        int len = 0;
        int end = s.length() - 1;

        if (s.length() % 2 == 0) {
            len = s.length() / 2;
        } else {
            len = (s.length() - 1) / 2;
        }

        for (int i = 0; i < len; i++) {

if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(end))) {
    return false;
}
        System.out.println(end);
        System.out.println(i);


        end -= 1;

        }


        return true;
    }
}