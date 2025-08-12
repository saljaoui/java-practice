import java.io.*;
import java.util.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1 ){ return; }
        String filePath = args[0];

        try (Scanner myScan = new Scanner(new File(filePath))) {
            while (myScan.hasNextLine()) {
                String data = myScan.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            // System.err.println("File not found: " + filePath);
        }
    }
}
