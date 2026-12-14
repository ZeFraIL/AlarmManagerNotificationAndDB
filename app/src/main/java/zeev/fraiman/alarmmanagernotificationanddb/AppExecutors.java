package zeev.fraiman.alarmmanagernotificationanddb;

import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class AppExecutors {

    private static final ExecutorService DISK_IO = Executors.newSingleThreadExecutor();
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static final Executor MAIN_THREAD = MAIN_HANDLER::post;

    private AppExecutors() {
        // Utility class
    }

    @NonNull
    public static ExecutorService diskIO() {
        return DISK_IO;
    }

    @NonNull
    public static Executor mainThread() {
        return MAIN_THREAD;
    }
}
