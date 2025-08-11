public class CleanExtract {
    public static String extract(String s) {
        String res = "";

if (!s.contains("|") && !s.isEmpty() && s.charAt(0) != '.') {
    return s;
}
        // your code here
        for (String str : s.split("\\|")) {

            int count = 0;
            boolean first = false;
            String correct_str = "";

            for (char character : str.toCharArray()) {
                // System.out.println(character);
                if (character ==  '.') {
                    count += 1;
                }
            }

            // System.out.println(str);
            // System.out.println(count);

            if (count == 0) {
                    correct_str += str;
                    continue;
            }


            for (char character : str.toCharArray()) {
                
                // System.out.println(character);
                // System.out.println(count);
                // System.out.println("=============");
                

                if (character ==  '.' && first == false) {
                    count -= 1;
                    first = true;
                } else if (character ==  '.' && count != 0) {
                    count -= 1;
                    if (count != 0) {
                        correct_str += character;
                    }
                } else if (count != 0 && first == true) {
                    // System.out.println(character);
                    correct_str += character;
                } else if (count == 0 && first == true) {
                    correct_str += character;
                }
            }

            // System.out.println(correct_str);
            // System.out.println(str);
            if (correct_str != "") {
                res += correct_str.trim() + " ";
            }
            // System.out.println(count);
        }

        return res.trim();
    }
}

//The|. quick brown. | what do you ..| .fox .|. Jumps over the lazy dog. .