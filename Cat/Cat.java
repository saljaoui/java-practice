import java.io.*;
import java.nio.file.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1 ){ return; }
        String filePath = args[0];

        byte[] content = Files.readAllBytes(Paths.get(args[0]));
        System.out.write(content);
    }
}
