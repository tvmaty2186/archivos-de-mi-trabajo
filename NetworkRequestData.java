package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_NetworkRequestData.class)
public abstract class NetworkRequestData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum RequestType {
        GET,
        POST
    }

    @NonNull
    public static NetworkRequestData create(@NonNull RequestType requestType, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, int i2, int i3) {
        return new AutoValue_NetworkRequestData(requestType, str, str2, str4, str3, i2, i3);
    }

    public abstract int connectionTimeoutMs();

    @Nullable
    public abstract String content();

    @NonNull
    public abstract String id();

    public abstract int readTimeoutMs();

    @NonNull
    public abstract RequestType requestType();

    @NonNull
    public abstract String url();

    @NonNull
    public abstract String userAgent();
}
