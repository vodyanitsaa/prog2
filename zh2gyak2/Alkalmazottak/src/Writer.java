import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Writer {
    public static void writeToFile(String fileName, String data){
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, StandardCharsets.UTF_8, true))){
            writer.println(data);
        }
        catch (Exception e){
            System.err.println(e);
        }
    }
}
