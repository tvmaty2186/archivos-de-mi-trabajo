package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import com.google.ads.interactivemedia.v3.internal.zzpu;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_LoggableException.class)
public abstract class LoggableException {
    @NonNull
    public static LoggableException create(@NonNull Throwable th) {
        return new AutoValue_LoggableException(th.getClass().getName(), th.getMessage(), zzpu.zza(th));
    }

    @Nullable
    public abstract String message();

    @Nullable
    public abstract String name();

    @Nullable
    public abstract String stackTrace();

    public static LoggableException create(String str, String str2, String str3) {
        return new AutoValue_LoggableException(str, str2, str3);
    }
}
