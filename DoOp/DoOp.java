// import java.util.Arrays;

public class DoOp {
    public static String operate(String[] args) {
        // your code here
        if (args.length != 3) { return "Error"; }

        if (args[1] == "+" || args[1] == "-" || args[1] == "*") {
            return first(args);
        } else if (args[1] == "%" || args[1] == "/") {
            return scand(args);
        }

        return "Error";
    }

    static String first(String[] args) {

        int first = Integer.parseInt(args[0]);
        int scand = Integer.parseInt(args[2]);

        if (args[1] == "+") {
            int res = Integer.parseInt(args[0]) + Integer.parseInt(args[2]);
            return Integer.toString(res);
        } else if (args[1] == "-") {
            int res = Integer.parseInt(args[0]) - Integer.parseInt(args[2]);
            return Integer.toString(res);
        } else {
            int res = Integer.parseInt(args[0]) * Integer.parseInt(args[2]);
            return Integer.toString(res); 
        }
    }

        static String scand(String[] args) {
        if (args[2] == "0") { return "Error"; }

        int first = Integer.parseInt(args[0]);
        int scand = Integer.parseInt(args[2]);

        if (args[1] == "/") {
            int res = Integer.parseInt(args[0]) / Integer.parseInt(args[2]);
            return Integer.toString(res);
        } else {
            int res = Integer.parseInt(args[0]) % Integer.parseInt(args[2]);
            return Integer.toString(res);
        }
    }
}