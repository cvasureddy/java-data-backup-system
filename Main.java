import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Map<String, Object> sampleData = new HashMap<>();
        sampleData.put("users", 1500);
        sampleData.put("version", "1.0");
        sampleData.put("sizeMB", 2450.75);

        BackupData backup = new BackupData(sampleData);

        FileUtils.createDirectory("backups");

        BinaryBackupService.save("backups/backup.dat", backup);
        CompressedBackupService.saveCompressed("backups/backup.dat.gz", backup);
        CSVHandler.exportToCSV("backups/backup.csv", sampleData);

        System.out.println("Backup completed successfully!");
    }
}