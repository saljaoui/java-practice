import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args.length < 2) {
            return;
        }

        String expectedResult = new String(Files.readAllBytes(Paths.get("result")));
        System.out.println(">>>>>>", expectedResult);

        byte[] content = Files.readAllBytes(Paths.get(args[0]));
        String str = new String(content, StandardCharsets.UTF_8);
        StringBuilder res = new StringBuilder();

        for (String s : str.split(" ")) {
            if (s.length() > 0) {
                res.append(s.substring(0, 1).toUpperCase()).append(s.substring(1));
                res.append(" ");
            }
            
        }

        if (res.length() > 0) {
            res.setLength(res.length() - 1);
        }

        try (FileWriter myWriter = new FileWriter(args[1])) {
            myWriter.write(res.toString());
        }
    }
}
