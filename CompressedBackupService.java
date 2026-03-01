import java.io.*;
import java.util.zip.*;

public class CompressedBackupService {

    public static void saveCompressed(String path, BackupData data) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new GZIPOutputStream(new FileOutputStream(path)))) {
            oos.writeObject(data);
        }
    }
}