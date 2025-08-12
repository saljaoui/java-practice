import java.io.*;
import java.nio.file.*;

public class FileSearch {
    public static String searchFile(String fileName) {
        try {
            for (Path p : (Iterable<Path>) Files.walk(Paths.get("documents"))::iterator) {
                if (Files.isRegularFile(p) && p.getFileName().toString().equals(fileName)) {
                    return p.toString();
                }
            }
        } catch (IOException e) {}
        return null;
    }
}
