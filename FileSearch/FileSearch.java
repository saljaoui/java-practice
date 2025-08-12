import java.io.*;

public class FileSearch {
    public static String searchFile(String fileName) {
        // your code here
        File myFile = new File(fileName);
        String absolute = myFile.getAbsolutePath();
        return absolute;
    }
}