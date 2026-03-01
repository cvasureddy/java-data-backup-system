import java.io.File;
import java.util.*;

public class VersionManager {

    public static List<File> listVersions(String dirPath) {
        File dir = new File(dirPath);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        return files != null ? Arrays.asList(files) : new ArrayList<>();
    }
}