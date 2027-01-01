package com.newleaf.app.android.victor.database;

import android.app.Application;
import android.os.Looper;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import defpackage.my5;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class DatabaseHelper {
    private static final String TAG = "DatabaseHelper";
    private static volatile DatabaseHelper instance;
    private final VictorRoomDatabase database;
    private static final Object LOCK = new Object();
    private static final CountDownLatch INIT_LATCH = new CountDownLatch(1);

    private DatabaseHelper(Application application) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.database = VictorRoomDatabase.create(application);
        } else {
            my5.h("Can't perform file I/O operation on main thread.");
            throw null;
        }
    }

    public static DatabaseHelper getInstance() {
        if (instance == null) {
            try {
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    INIT_LATCH.await(300L, TimeUnit.MILLISECONDS);
                } else {
                    INIT_LATCH.await();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return instance;
    }

    public static void init(Application application) {
        if (instance != null) {
            return;
        }
        synchronized (LOCK) {
            if (instance != null) {
                return;
            }
            try {
                instance = new DatabaseHelper(application);
            } catch (Throwable unused) {
            }
            INIT_LATCH.countDown();
        }
    }

    public VictorRoomDatabase getDatabase() {
        return this.database;
    }
}
