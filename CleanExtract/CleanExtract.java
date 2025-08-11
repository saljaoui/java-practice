public class CleanExtract {
    public static String extract(String s) {
        String res = "";

        if (!s.contains("|")) {
            return s.replace(".", "");
        }
        // your code here
        for (String str : s.split("\\|")) {
            // System.out.println(str);

            int count = 0;
            boolean first = false;
            String correct_str = "";

            for (char character : str.toCharArray()) {
                // System.out.println(character);
                if (character ==  '.') {
                    count += 1;
                }
            }
            if (count == 0) {
                    correct_str += str;
                    continue;
            }


            for (char character : str.toCharArray()) {
                // System.out.println(character);

                if (character ==  '.' && first == false) {
                    count -= 1;
                    first = true;
                } else if (character ==  '.' && count != 0) {
                    count -= 1;
                    if (count != 0) {
                        correct_str += character;
                    }
                } else if (count != 0 && first == true) {
                    correct_str += character;
                }
            }

            // System.out.println(correct_str);
            if (correct_str != "") {
res += correct_str.trim() + " ";
            }
            // System.out.println(count);
        }

        return res.trim();
    }
}

//The|. quick brown. | what do you ..| .fox .|. Jumps over the lazy dog. .