import java.io.*;

public class BinaryBackupService {

    public static void save(String path, BackupData data) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(data);
        }
    }

    public static BackupData load(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (BackupData) ois.readObject();
        }
    }
}