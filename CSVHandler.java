import java.io.*;
import java.util.*;

public class CSVHandler {

    public static void exportToCSV(String path, Map<String, Object> data) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("Key,Value\n");
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue() + "\n");
            }
        }
    }
}