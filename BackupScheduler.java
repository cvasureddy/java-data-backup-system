import java.util.concurrent.*;

public class BackupScheduler {

    public static void schedule(Runnable task, int seconds) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(task, 0, seconds, TimeUnit.SECONDS);
    }
}