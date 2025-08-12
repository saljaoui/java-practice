import java.io.*;
import java.nio.file.*;

public class FileManager {

    public static void createFile(String fileName, String content) throws IOException {
        // your code here
      FileWriter myFile = new FileWriter(fileName);
      myFile.write(content);
      myFile.close();
    }

    public static String getContentFile(String fileName) throws IOException {
        // your code here
        Path filePath = Paths.get(fileName);
        try {
            String content = Files.readString(filePath);
            return content;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static void deleteFile(String fileName) {
        // your code here
        File myFile = new File(fileName);
        myFile.delete();
    }
}
