package com.aliyun.sls.android.ot.utils;

import android.os.SystemClock;
import j$.util.DesugarTimeZone;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum TimeUtils {
    instance;

    private final long start = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    private final long nanoTime = System.nanoTime();

    TimeUtils() {
    }

    public Date getDate() {
        return Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC")).getTime();
    }

    public Long getTime() {
        return Long.valueOf(getDate().getTime());
    }

    public Long getUptimeMillis() {
        return Long.valueOf(SystemClock.uptimeMillis());
    }

    public Long now() {
        return Long.valueOf((System.nanoTime() - this.nanoTime) + this.start);
    }
}
