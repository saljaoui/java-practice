import java.io.*;

public class FileSearch {
public static String searchFile(String fileName) {
    File myFile = new File(fileName);
    if (myFile.exists()) {
        return myFile.getAbsolutePath();
    }
    return null;
}
}