import java.io.Serializable;
import java.util.*;

public class BackupData implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private Date timestamp;
    private Map<String, Object> data;

    public BackupData(Map<String, Object> data) {
        this.id = UUID.randomUUID().toString();
        this.timestamp = new Date();
        this.data = new HashMap<>(data);
    }

    public String getId() { return id; }
    public Date getTimestamp() { return timestamp; }
    public Map<String, Object> getData() { return data; }
}