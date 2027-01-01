package com.newleaf.app.android.victor.manager;

import android.os.SystemClock;
import com.crazymaple.common.base.AppConfig;
import defpackage.ex0;
import defpackage.tt8;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static volatile long b;
    public static volatile long c;
    public static final Object a = new Object();
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static long a() {
        File file = new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "video");
        long j = 0;
        if (file.exists() && file.isDirectory()) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.lastModified() < timeInMillis) {
                        long jC = c(file2);
                        if (ex0.d(file2)) {
                            j += jC;
                        }
                    }
                }
            }
        }
        return j;
    }

    public static File b() {
        return new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "algorithm_ad_strategy");
    }

    public static long c(File file) {
        File[] fileArrListFiles = file.listFiles();
        long jC = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jC += file2.isDirectory() ? c(file2) : file2.length();
            }
        }
        return jC;
    }

    public static void d(long j, long j2, String str) {
        try {
            tt8.a.m("m_performance_event", str, kotlin.collections.b.g(new Pair("available_mb", Long.valueOf(j)), new Pair("freed_mb", Long.valueOf(j2))));
        } catch (Exception unused) {
        }
    }

    public static void e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - c >= 3600000 && d.compareAndSet(false, true)) {
            c = jElapsedRealtime;
            try {
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.a(new DiskCacheManager$scheduleBackgroundCheck$3(null));
            } catch (Throwable unused) {
                d.set(false);
            }
        }
    }
}
