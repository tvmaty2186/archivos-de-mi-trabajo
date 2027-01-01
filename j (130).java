package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.os.StatFs;
import defpackage.gf8;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public final ActivityManager a;
    public final StatFs b;

    public j(ActivityManager activityManager, StatFs statFs) {
        this.a = activityManager;
        this.b = statFs;
    }

    public final long a() {
        Object objR = gf8.R(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalInternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                StatFs statFs = this.this$0.b;
                statFs.getClass();
                return Long.valueOf(statFs.getTotalBytes());
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = 0L;
        }
        return ((Number) objR).longValue();
    }

    public final long b() {
        Object objR = gf8.R(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalRAM$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ActivityManager activityManager = this.this$0.a;
                activityManager.getClass();
                activityManager.getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = 0L;
        }
        return ((Number) objR).longValue();
    }
}
